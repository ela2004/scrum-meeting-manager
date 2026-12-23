package tn.scrum.meeting_service.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.scrum.meeting_service.client.MemberClient;
import tn.scrum.meeting_service.dto.MeetingInput;
import tn.scrum.meeting_service.dto.MeetingResponse;
import tn.scrum.meeting_service.dto.MemberDto;
import tn.scrum.meeting_service.dto.ParticipantResponse;
import tn.scrum.meeting_service.kafka.MeetingEventPublisher;
import tn.scrum.meeting_service.model.Meeting;
import tn.scrum.meeting_service.model.MeetingParticipant;
import tn.scrum.meeting_service.model.MeetingStatus;
import tn.scrum.meeting_service.repository.MeetingRepository;
import tn.scrum.meeting_service.security.RoleGuard;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static tn.scrum.meeting_service.model.MeetingStatus.*;

@Service
public class MeetingService {

    private static final Map<MeetingStatus, Set<MeetingStatus>> ALLOWED = Map.of(
            DRAFT, Set.of(SCHEDULED, CANCELLED),
            SCHEDULED, Set.of(OPEN, CANCELLED),
            OPEN, Set.of(CLOSED, CANCELLED),
            CLOSED, Set.of(),
            CANCELLED, Set.of());

    private final MeetingRepository repository;
    private final MemberClient memberClient;
    private final RoleGuard roleGuard;
    private final MeetingEventPublisher eventPublisher;

    public MeetingService(MeetingRepository repository, MemberClient memberClient,
                          RoleGuard roleGuard, MeetingEventPublisher eventPublisher) {
        this.repository = repository;
        this.memberClient = memberClient;
        this.roleGuard = roleGuard;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public MeetingResponse create(Long memberId, MeetingInput in) {
        roleGuard.requireScrumMaster(memberId);
        Meeting m = new Meeting();
        m.setCreatedBy(memberId);
        apply(m, in);
        return toResponse(repository.save(m));
    }

    @Transactional(readOnly = true)
    public List<MeetingResponse> list(Long memberId) {
        MemberDto member = roleGuard.requireMember(memberId);
        List<Meeting> meetings = "SCRUM_MASTER".equals(member.getRole())
                ? repository.findByCreatedBy(memberId)
                : repository.findDistinctByParticipants_MemberIdAndStatusNot(memberId, DRAFT);
        return meetings.stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public MeetingResponse get(Long id, Long memberId) {
        MemberDto member = roleGuard.requireMember(memberId);
        Meeting m = find(id);
        if ("SCRUM_MASTER".equals(member.getRole())) {
            checkOwner(m, memberId);
        } else {
            if (m.getStatus() == DRAFT) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Réunion introuvable");
            }
            boolean invited = m.getParticipants().stream()
                    .anyMatch(p -> p.getMemberId().equals(memberId));
            if (!invited) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Vous n'êtes pas invité");
            }
        }
        return toResponse(m);
    }

    @Transactional
    public MeetingResponse update(Long id, Long memberId, MeetingInput in) {
        roleGuard.requireScrumMaster(memberId);
        Meeting m = find(id);
        checkOwner(m, memberId);
        if (m.getStatus() != DRAFT && m.getStatus() != SCHEDULED) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Une réunion n'est modifiable qu'en statut DRAFT ou SCHEDULED");
        }
        apply(m, in);
        return toResponse(repository.save(m));
    }

    @Transactional
    public MeetingResponse changeStatus(Long id, Long memberId, MeetingStatus target) {
        roleGuard.requireScrumMaster(memberId);
        Meeting m = find(id);
        checkOwner(m, memberId);
        if (!ALLOWED.get(m.getStatus()).contains(target)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Transition interdite : " + m.getStatus() + " -> " + target);
        }
        m.setStatus(target);
        Meeting saved = repository.save(m);
        eventPublisher.publish(saved, target);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<ParticipantResponse> participants(Long id, Long memberId) {
        roleGuard.requireScrumMaster(memberId);
        Meeting m = find(id);
        checkOwner(m, memberId);
        return toResponse(m).getParticipants();
    }

    // ---------- méthodes privées ----------

    private Meeting find(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Réunion introuvable"));
    }

    private void checkOwner(Meeting m, Long memberId) {
        if (!memberId.equals(m.getCreatedBy())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Cette réunion n'est pas la vôtre");
        }
    }

    private void apply(Meeting m, MeetingInput in) {
        if (in.getEndTime().isBefore(in.getStartTime())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "L'heure de fin doit être après l'heure de début");
        }
        m.setTitle(in.getTitle());
        m.setType(in.getType());
        m.setDate(in.getDate());
        m.setStartTime(in.getStartTime());
        m.setEndTime(in.getEndTime());
        m.setDescription(in.getDescription());
        m.setDeadline(in.getDeadline());
        syncParticipants(m, in.getParticipantIds());
    }

    private void syncParticipants(Meeting m, List<Long> rawIds) {
        List<Long> ids = rawIds == null ? List.of() : rawIds.stream().distinct().toList();
        List<MemberDto> members = ids.isEmpty() ? List.of() : memberClient.findByIds(ids);
        if (members.size() != ids.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Membre invité inconnu");
        }
        // on retire ceux qui ne sont plus invités, on garde hasResponded des autres
        m.getParticipants().removeIf(p -> !ids.contains(p.getMemberId()));
        for (MemberDto member : members) {
            boolean already = m.getParticipants().stream()
                    .anyMatch(p -> p.getMemberId().equals(member.getId()));
            if (!already) {
                MeetingParticipant p = new MeetingParticipant();
                p.setMeeting(m);
                p.setMemberId(member.getId());
                p.setMemberName(member.getFirstName());
                p.setHasResponded(false);
                m.getParticipants().add(p);
            }
        }
    }

    private MeetingResponse toResponse(Meeting m) {
        List<ParticipantResponse> ps = m.getParticipants().stream()
                .map(p -> new ParticipantResponse(p.getMemberId(), p.getMemberName(), p.isHasResponded()))
                .toList();
        return new MeetingResponse(m.getId(), m.getTitle(), m.getType(), m.getStatus(),
                m.getDate(), m.getStartTime(), m.getEndTime(), m.getDescription(),
                m.getDeadline(), m.getCreatedBy(), ps);
    }
}
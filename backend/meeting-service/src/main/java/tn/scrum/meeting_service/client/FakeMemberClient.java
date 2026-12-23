package tn.scrum.meeting_service.client;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import tn.scrum.meeting_service.dto.MemberDto;

import java.util.List;
import java.util.Optional;

@Component
@Profile("mock")
public class FakeMemberClient implements MemberClient {

    private static final String PASSWORD = "password123";
    private static final List<MemberDto> MEMBERS = List.of(
            new MemberDto(1L, "Nour", "Trabelsi", "sm@demo.tn", "SCRUM_MASTER"),
            new MemberDto(4L, "Sara", "Ben Ali", "sara@demo.tn", "DEVELOPER"),
            new MemberDto(5L, "Ahmed", "Mansour", "ahmed@demo.tn", "DEVELOPER"));

    @Override
    public Optional<MemberDto> authenticate(String email, String password) {
        return MEMBERS.stream()
                .filter(m -> m.getEmail().equalsIgnoreCase(email) && PASSWORD.equals(password))
                .findFirst();
    }

    @Override
    public Optional<MemberDto> findById(Long id) {
        return MEMBERS.stream().filter(m -> m.getId().equals(id)).findFirst();
    }

    @Override
    public List<MemberDto> findByIds(List<Long> ids) {
        return MEMBERS.stream().filter(m -> ids.contains(m.getId())).toList();
    }

    @Override
    public List<MemberDto> listAll() { return MEMBERS; }
}
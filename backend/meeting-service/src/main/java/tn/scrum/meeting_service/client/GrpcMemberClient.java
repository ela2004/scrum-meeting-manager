package tn.scrum.meeting_service.client;

import io.grpc.StatusRuntimeException;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.scrum.meeting_service.dto.MemberDto;
import tn.scrum.member.grpc.*;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

@Service
@Profile("!mock")
public class GrpcMemberClient implements MemberClient {

    @GrpcClient("member-service")
    private MemberServiceGrpc.MemberServiceBlockingStub stub;

    @Override
    public Optional<MemberDto> authenticate(String email, String password) {
        return call(() -> {
            MemberReply r = stub.authenticate(
                    AuthRequest.newBuilder().setEmail(email).setPassword(password).build());
            return r.getFound() ? Optional.of(toDto(r)) : Optional.<MemberDto>empty();
        });
    }

    @Override
    public Optional<MemberDto> findById(Long id) {
        return call(() -> {
            MemberReply r = stub.getMember(GetMemberRequest.newBuilder().setId(id).build());
            return r.getFound() ? Optional.of(toDto(r)) : Optional.<MemberDto>empty();
        });
    }

    @Override
    public List<MemberDto> findByIds(List<Long> ids) {
        return call(() -> stub.getMembersByIds(
                        GetMembersRequest.newBuilder().addAllIds(ids).build())
                .getMembersList().stream().filter(MemberReply::getFound).map(this::toDto).toList());
    }

    @Override
    public List<MemberDto> listAll() {
        return call(() -> stub.listMembers(ListMembersRequest.getDefaultInstance())
                .getMembersList().stream().map(this::toDto).toList());
    }

    private MemberDto toDto(MemberReply r) {
        return new MemberDto(r.getId(), r.getFirstName(), r.getLastName(), r.getEmail(), r.getRole());
    }

    private <T> T call(Supplier<T> action) {
        try {
            return action.get();
        } catch (StatusRuntimeException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Service des membres indisponible");
        }
    }
}
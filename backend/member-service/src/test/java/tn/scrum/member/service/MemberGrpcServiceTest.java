package tn.scrum.member.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import io.grpc.stub.StreamObserver;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;
import tn.scrum.member.Member;
import tn.scrum.member.MemberRepository;
import tn.scrum.member.Role;
import tn.scrum.member.grpc.AuthRequest;
import tn.scrum.member.grpc.GetMemberRequest;
import tn.scrum.member.grpc.MemberReply;

@ExtendWith(MockitoExtension.class)
class MemberGrpcServiceTest {
    @Mock
    MemberRepository repo;
    @Mock StreamObserver<MemberReply> out;
    @InjectMocks
    MemberGrpcService service;

    private MemberReply reply() {
        ArgumentCaptor<MemberReply> captor = ArgumentCaptor.forClass(MemberReply.class);
        verify(out).onNext(captor.capture());
        return captor.getValue();
    }

    @ParameterizedTest
    @CsvSource({"password123,true", "wrong,false"})
    void authenticateChecksPassword(String password, boolean expected) {
        Member m = new Member("Sara", "Ben Ali", "sara@demo.tn",
                new BCryptPasswordEncoder().encode("password123"), Role.DEVELOPER);
        ReflectionTestUtils.setField(m, "id", 4L);
        when(repo.findByEmail("sara@demo.tn")).thenReturn(Optional.of(m));

        service.authenticate(AuthRequest.newBuilder()
                .setEmail("sara@demo.tn").setPassword(password).build(), out);

        assertEquals(expected, reply().getFound());
    }

    @Test
    void unknownIdIsNotFound() {
        when(repo.findById(999L)).thenReturn(Optional.empty());
        service.getMember(GetMemberRequest.newBuilder().setId(999).build(), out);
        assertFalse(reply().getFound());
    }
}

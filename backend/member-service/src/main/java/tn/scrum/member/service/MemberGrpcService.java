package tn.scrum.member.service;

import java.util.List;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import tn.scrum.member.Member;
import tn.scrum.member.MemberRepository;
import tn.scrum.member.grpc.*;

@GrpcService
public class MemberGrpcService extends MemberServiceGrpc.MemberServiceImplBase {
    private final MemberRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public MemberGrpcService(MemberRepository repo) {
        this.repo = repo;
    }

    @Override
    public void authenticate(AuthRequest req, StreamObserver<MemberReply> out) {
        send(out, repo.findByEmail(req.getEmail())
                .filter(m -> encoder.matches(req.getPassword(), m.getPasswordHash()))
                .map(this::toReply).orElse(notFound()));
    }

    @Override
    public void getMember(GetMemberRequest req, StreamObserver<MemberReply> out) {
        send(out, repo.findById(req.getId()).map(this::toReply).orElse(notFound()));
    }

    @Override
    public void getMembersByIds(GetMembersRequest req, StreamObserver<MembersReply> out) {
        send(out, toList(repo.findAllById(req.getIdsList())));
    }

    @Override
    public void listMembers(ListMembersRequest req, StreamObserver<MembersReply> out) {
        send(out, toList(repo.findAll()));
    }

    private <T> void send(StreamObserver<T> out, T reply) {
        out.onNext(reply);
        out.onCompleted();
    }

    private MemberReply notFound() {
        return MemberReply.newBuilder().setFound(false).build();
    }

    private MembersReply toList(List<Member> members) {
        return MembersReply.newBuilder()
                .addAllMembers(members.stream().map(this::toReply).toList())
                .build();
    }

    private MemberReply toReply(Member m) {
        return MemberReply.newBuilder().setFound(true).setId(m.getId())
                .setFirstName(m.getFirstName()).setLastName(m.getLastName())
                .setEmail(m.getEmail()).setRole(m.getRole().name()).build();
    }
}

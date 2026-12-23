package tn.scrum.meeting_service.client;

import tn.scrum.meeting_service.dto.MemberDto;

import java.util.List;
import java.util.Optional;

public interface MemberClient {
    Optional<MemberDto> authenticate(String email, String password);
    Optional<MemberDto> findById(Long id);
    List<MemberDto> findByIds(List<Long> ids);
    List<MemberDto> listAll();
}
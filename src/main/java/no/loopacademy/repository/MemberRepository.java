package no.loopacademy.repository;

import no.loopacademy.Data.Member;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {
    void register(Member member);
    void remove(Member member);
    void update(String memberId, Member updatedMember);
    Optional<Member> findById(String memberId);
    List<Member> findAll();
}

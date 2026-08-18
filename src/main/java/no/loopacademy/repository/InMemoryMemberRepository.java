package no.loopacademy.repository;

import no.loopacademy.Data.Member;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class InMemoryMemberRepository implements MemberRepository {

    private final List<Member> members = new ArrayList<>();

    @Override
    public void register(Member member) {
        members.add(member);
    }

    @Override
    public void remove(Member member) {
        members.removeIf(m -> Objects.equals(m.getMemberId(), member.getMemberId()));
    }

    @Override
    public void update(String memberId, Member updatedMember) {
        findById(memberId).ifPresent(m -> {
            m.setName(updatedMember.getName());
            m.setMemberId(updatedMember.getMemberId());
        });
    }

    @Override
    public Optional<Member> findById(String memberId) {
        return members.stream()
                .filter(m -> Objects.equals(m.getMemberId(), memberId))
                .findFirst();
    }

    @Override
    public List<Member> findAll() {
        return new ArrayList<>(members);
    }
}

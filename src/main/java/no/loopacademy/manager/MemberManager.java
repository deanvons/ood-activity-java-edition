package no.loopacademy.manager;

import no.loopacademy.Data.Member;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class MemberManager {

    private final List<Member> members = new ArrayList<>();

    public void registerMember(Member member) {
        members.add(member);
    }

    public void removeMember(Member member) {
        members.remove(member);
    }

    public void updateMember(String memberId, Member updatedMember) {
        Member member = findMember(memberId);
        if (member != null) {
            member.setName(updatedMember.getName());
            member.setMemberId(updatedMember.getMemberId());
        }
    }

    public Member findMember(String memberId) {
        for (Member member : members) {
            if (Objects.equals(member.getMemberId(), memberId)) return member;
        }
        return null;
    }

    public List<Member> getMembers() {
        return new ArrayList<>(members);
    }
}

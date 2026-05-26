package com.kouire71.pension.api.member.repository;

import com.kouire71.pension.api.member.domain.Member;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//@Primary
@Repository
public class MemoryMemberRepository implements MemberRepository {

    private Long sequence = 0L;

    private Map<Long, Member> memberMap = new HashMap<Long, Member>();

    public void save(Member member) {
        sequence++;
        member.setMemoryMemberId(sequence);

        memberMap.put(member.getId(), member);
    }

    public Member findById(Long memberId) {

        return memberMap.get(memberId);
    }

    public Member findByEmail(String memberEmail) {

        List<Member> members = new ArrayList<>(memberMap.values());

        Member findMember = members.stream().filter(member -> member.getEmail().equals(memberEmail))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("해당 이메일 없음"));

        return findMember;
    }

    public List<Member> findAll() {

        return new ArrayList<>(memberMap.values());
    }
}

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
        member.setId(sequence);

        memberMap.put(member.getId(), member);
    }

//    테스트 메서드
    public Member findById(Long memberId) {
        return memberMap.get(memberId);
    }

    public List<Member> findAll() {
        return new ArrayList<>(memberMap.values());
    }
}

package com.kouire71.pension.api.member.repository;

import com.kouire71.pension.api.member.domain.Member;

import java.util.List;

public interface MemberRepository {

    void save(Member member);

    Member findById(Long userId);

    List<Member> findAll();
}

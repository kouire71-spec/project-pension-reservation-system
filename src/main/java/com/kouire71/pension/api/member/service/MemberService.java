package com.kouire71.pension.api.member.service;

import com.kouire71.pension.api.member.domain.Member;
import com.kouire71.pension.api.member.dto.CreateMemberRequestDto;
import com.kouire71.pension.api.member.dto.MemberListResponseDto;
import com.kouire71.pension.api.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MemberService {

    private final MemberRepository memberRepository;

    public Long register(CreateMemberRequestDto curd) {

        Member member = Member.create(curd.getMemberName(), curd.getAddress(), curd.getPhoneNumber(), curd.getEmail());

        memberRepository.save(member);

        return member.getId();
    }

//    테스트 메서드(DTO 미적용)
    public Member findById(Long userId) {

        return memberRepository.findById(userId);
    }

    public List<MemberListResponseDto> findAll() {

        List<Member> members = memberRepository.findAll();

        return members.stream().map(member -> new MemberListResponseDto(
                member.getId(),
                member.getMemberName(),
                member.getAddress(),
                member.getPhoneNumber(),
                member.getEmail()
        )).toList();
    }
}

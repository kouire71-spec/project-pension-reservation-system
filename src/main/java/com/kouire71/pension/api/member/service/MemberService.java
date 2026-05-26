package com.kouire71.pension.api.member.service;

import com.kouire71.pension.api.member.domain.Member;
import com.kouire71.pension.api.member.dto.MemberRequestDto;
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

    public Long register(MemberRequestDto mrd) {

        Member member = Member.create(mrd.getMemberName(), mrd.getAddress(), mrd.getPhoneNumber(), mrd.getEmail());

        memberRepository.save(member);

        return member.getId();
    }

    public Member findById(Long memberId) {

        return memberRepository.findById(memberId);
    }

    public Member findByEmail(String memberEmail) {

        return memberRepository.findByEmail(memberEmail);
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

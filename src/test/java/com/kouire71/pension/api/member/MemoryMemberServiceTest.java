package com.kouire71.pension.api.member;

import com.kouire71.pension.api.member.domain.Member;
import com.kouire71.pension.api.member.dto.MemberRequestDto;
import com.kouire71.pension.api.member.repository.MemoryMemberRepository;
import com.kouire71.pension.api.member.service.MemberService;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MemoryMemberServiceTest {

    @Test
    void 회원등록_성공() {

        System.out.println("회원등록 테스트");
//        given
        MemoryMemberRepository memoryMemberRepository = new MemoryMemberRepository();
        MemberService memberService = new MemberService(memoryMemberRepository);

        MemberRequestDto mrd = new MemberRequestDto("바나나", "testAddress",
                "01011112222", "test@test.com");

//        when
        Long memberId = memberService.register(mrd);

//        then
        Assertions.assertThat(memberService.findById(memberId).getMemberName()).isEqualTo("바나나");
    }

    @Test
    void 회원조회_전체_성공() {

        System.out.println("회원조회 전체 테스트");
//        given
        MemoryMemberRepository memoryMemberRepository = new MemoryMemberRepository();
        MemberService memberService = new MemberService(memoryMemberRepository);

        MemberRequestDto mrd = new MemberRequestDto("바나나", "testAddress",
                "01011112222", "test@test.com");

        MemberRequestDto mrd2 = new MemberRequestDto("바나나2", "testAddress",
                "01011112222", "test@test.com");

//        when
        memberService.register(mrd);
        memberService.register(mrd2);

//        then
        List<Member> result = memoryMemberRepository.findAll();
        Assertions.assertThat(result.size()).isEqualTo(2);
    }
}

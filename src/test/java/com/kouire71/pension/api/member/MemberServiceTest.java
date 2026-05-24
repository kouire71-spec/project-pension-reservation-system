package com.kouire71.pension.api.member;

import com.kouire71.pension.api.member.domain.Member;
import com.kouire71.pension.api.member.dto.CreateMemberRequestDto;
import com.kouire71.pension.api.member.dto.MemberListResponseDto;
import com.kouire71.pension.api.member.repository.MemberRepository;
import com.kouire71.pension.api.member.service.MemberService;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
@Rollback(value = true)
public class MemberServiceTest {

    @Autowired MemberService memberService;

    @Test
    void 회원등록_스프링부트_성공() {

        /* 스프링 부트 테스트를 통해 메모리 레포지토리(@Primary)와 서비스 클래스를 의존관계 주입받을 경우
        @Entity @Transactional Entity manager을 비롯한 Jpa가 적용되지 않을뿐 스프링 컨테이너는 정상동작함을 확인 */

        System.out.println("회원등록 스프링 & 메모리 레포지토리 테스트");
//        given
//        MemoryMemberRepository memoryMemberRepository = new MemoryMemberRepository();
//        MemberService memberService = new MemberService(memoryMemberRepository);

        CreateMemberRequestDto curd = new CreateMemberRequestDto("바나나", "testAddress",
                "01011112222", "test@test.com");

//        when
        Long memberId = memberService.register(curd);

//        then
        Assertions.assertThat(memberService.findById(memberId).getMemberName()).isEqualTo("바나나");
    }

    @Test
    void 회원등록_성공() {

        System.out.println("회원등록 테스트");
        // given
        CreateMemberRequestDto member = new CreateMemberRequestDto("자두", "testAddress",
                "01011112222", "test@test.com");

        // when
        Long memberId = memberService.register(member);
//        persist 시점에 id값을 확보하므로 transaction rollback과 상관없이 id값은 증가한다
        System.out.println("memberId = " + memberId);

        // then
        Member findMember = memberService.findById(memberId);
        Assertions.assertThat(findMember.getMemberName()).isEqualTo("자두");
    }

    @Test
    void 여러회원등록_성공() {
        // given
        CreateMemberRequestDto member = new CreateMemberRequestDto("자두", "testAddress",
                "01011112222", "test@test.com");
        CreateMemberRequestDto member2 = new CreateMemberRequestDto("자두2", "testAddress",
                "01011112222", "test@test.com");

        // when
        List<MemberListResponseDto> beforeResult = memberService.findAll();

        memberService.register(member);
        memberService.register(member2);

        List<MemberListResponseDto> afterResult = memberService.findAll();

        // then
        assertThat(afterResult.size()).isEqualTo(beforeResult.size() + 2);
    }
}

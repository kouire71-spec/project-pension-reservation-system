package com.kouire71.pension.api.member.controller;

import com.kouire71.pension.api.member.dto.CreateMemberRequestDto;
import com.kouire71.pension.api.member.dto.MemberListResponseDto;
import com.kouire71.pension.api.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api")
@RestController
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/members/new")
    public String join(@RequestBody CreateMemberRequestDto curd) {

        memberService.register(curd);

        return "회원가입 완료!";
    }

    @GetMapping("/members")
    public List<MemberListResponseDto> findAll() {

        return memberService.findAll();
    }

}

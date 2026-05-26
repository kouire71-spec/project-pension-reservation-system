package com.kouire71.pension.api.member.controller;

import com.kouire71.pension.api.member.dto.MemberRequestDto;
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
    public String register(@RequestBody MemberRequestDto mrd) {

        memberService.register(mrd);

        return "회원가입 성공!";
    }

    @GetMapping("/members")
    public List<MemberListResponseDto> findAll() {

        return memberService.findAll();
    }

}

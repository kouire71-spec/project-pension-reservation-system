package com.kouire71.pension.api.member;

import com.kouire71.pension.api.member.controller.MemberController;
import com.kouire71.pension.api.member.dto.MemberListResponseDto;
import com.kouire71.pension.api.member.service.MemberService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

@WebMvcTest(MemberController.class)
public class MemberControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private MemberService memberService;

    @Test
    void 회원등록_성공() throws Exception {

        System.out.println("회원등록 테스트");
//        given
        String json = """
                    {
                    "memberName": "test",
                    "address": "testAddress",
                    "phoneNumber": "01011112222",
                    "email": "test@test.com"
                    }
                    """;

//        when
//        then
        mockMvc.perform(post("/api/members/new")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    void 회원조회_전체_성공() throws Exception {

        System.out.println("회원조회 전체 테스트");
//        given
        given(memberService.findAll()).willReturn(List.of(
                new MemberListResponseDto(1L, "김삿갓", "testAddress", "01011112222", "test@test.com"),
                new MemberListResponseDto(2L, "파인애플", "testAddress", "01011112222", "test@test.com")
        ));

//        when
//        then
        mockMvc.perform(get("/api/members"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].memberName").value("김삿갓"));

    }
}

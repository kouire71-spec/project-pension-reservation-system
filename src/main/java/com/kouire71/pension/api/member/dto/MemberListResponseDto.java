package com.kouire71.pension.api.member.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MemberListResponseDto {

    private Long id;

    private String memberName;

    private String address;

    private String phoneNumber;

    private String email;
}

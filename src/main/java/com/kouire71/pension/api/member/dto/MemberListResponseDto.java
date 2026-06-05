package com.kouire71.pension.api.member.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class MemberListResponseDto {

    private final Long id;

    private final String memberName;

    private final String address;

    private final String phoneNumber;

    private final String email;

    public MemberListResponseDto(
            Long id,
            String memberName,
            String address,
            String phoneNumber,
            String email
    ) {
        this.id = id;
        this.memberName = memberName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }
}

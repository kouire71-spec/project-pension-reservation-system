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

    @JsonCreator
    public MemberListResponseDto(
            @JsonProperty("id") Long id,
            @JsonProperty("memberName") String memberName,
            @JsonProperty("address") String address,
            @JsonProperty("phoneNumber") String phoneNumber,
            @JsonProperty("email") String email
    ) {
        this.id = id;
        this.memberName = memberName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }
}

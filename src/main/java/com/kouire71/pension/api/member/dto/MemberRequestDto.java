package com.kouire71.pension.api.member.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
public class MemberRequestDto {

    private final String memberName;

    private final String address;

    private final String phoneNumber;

    private final String email;

    @JsonCreator
    public MemberRequestDto(
            @JsonProperty("memberName") String memberName,
            @JsonProperty("address") String address,
            @JsonProperty("phoneNumber") String phoneNumber,
            @JsonProperty("email") String email
    ) {
        this.memberName = memberName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }
}

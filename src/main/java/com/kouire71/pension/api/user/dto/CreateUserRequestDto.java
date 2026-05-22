package com.kouire71.pension.api.user.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CreateUserRequestDto {

    private String userName;

    private String address;

    private String phoneNumber;

    private String email;
}

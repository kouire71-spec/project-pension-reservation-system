package com.kouire71.pension.api.user.controller;

import com.kouire71.pension.api.user.domain.User;
import com.kouire71.pension.api.user.dto.CreateUserRequestDto;
import com.kouire71.pension.api.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api")
@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/user")
    public String join(@RequestBody CreateUserRequestDto curd) {

        User user = new User();

        user.setUserName(curd.getUserName());
        user.setAddress(curd.getAddress());
        user.setPhoneNumber(curd.getPhoneNumber());
        user.setEmail(curd.getEmail());

        userService.register(user);

        return "회원가입 완료!";
    }

}

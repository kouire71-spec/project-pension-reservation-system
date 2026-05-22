package com.kouire71.pension.api.user.service;

import com.kouire71.pension.api.user.domain.User;
import com.kouire71.pension.api.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public Long register(User user) {

        userRepository.save(user);

        return user.getId();
    }
}

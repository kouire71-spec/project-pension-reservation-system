package com.kouire71.pension.api.user;

import com.kouire71.pension.api.user.domain.User;
import com.kouire71.pension.api.user.repository.MemoryUserRepository;
import com.kouire71.pension.api.user.service.UserService;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class MemoryUserRepositoryTest {

    @Test
    void 회원등록() {

        System.out.println("회원등록 테스트");
//        given
        MemoryUserRepository memoryUserRepository = new MemoryUserRepository();
        UserService userService = new UserService(memoryUserRepository);

        User user = new User();
        user.setUserName("홍길동");
        user.setAddress("testAddress");
        user.setPhoneNumber("01011112222");
        user.setEmail("test@test.com");

//        when
        userService.register(user);

//        then
        User findUser = memoryUserRepository.findById(user.getId());
        Assertions.assertThat(findUser).isSameAs(user);
    }
    @Test
    void 회원등록전체() {

        System.out.println("회원등록전체 테스트");
//        given
        MemoryUserRepository memoryUserRepository = new MemoryUserRepository();
        UserService userService = new UserService(memoryUserRepository);

        User user = new User();
        user.setUserName("홍길동");
        user.setAddress("testAddress");
        user.setPhoneNumber("01011112222");
        user.setEmail("test@test.com");

        User user2 = new User();
        user2.setUserName("홍길동2");
        user2.setAddress("testAddress");
        user2.setPhoneNumber("01011112222");
        user2.setEmail("test@test.com");

//        when
        userService.register(user);
        userService.register(user2);

//        then
        List<User> result = memoryUserRepository.findAll();
        Assertions.assertThat(result.size()).isEqualTo(2);
    }
}

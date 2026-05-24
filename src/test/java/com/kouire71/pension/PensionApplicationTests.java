package com.kouire71.pension;

import com.kouire71.pension.api.member.repository.MemoryMemberRepository;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootTest
class PensionApplicationTests {

	@Test
	void contextLoads() {
	}

    @Test
    void 컨테이너싱글톤() {
//        given
        ApplicationContext ac = new AnnotationConfigApplicationContext(PensionApplication.class);
//        ApplicationContext ac = new AnnotationConfigApplicationContext("com.kouire71.pension");

        MemoryMemberRepository memoryMemberRepository = ac.getBean("memoryUserRepository", MemoryMemberRepository.class);
        MemoryMemberRepository memoryMemberRepository2 = ac.getBean("memoryUserRepository", MemoryMemberRepository.class);

//        when
//        then
        System.out.println(memoryMemberRepository == memoryMemberRepository2);
    }

}

package com.kouire71.pension;

import com.kouire71.pension.api.user.repository.MemoryUserRepository;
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

        MemoryUserRepository memoryUserRepository = ac.getBean("memoryUserRepository", MemoryUserRepository.class);
        MemoryUserRepository memoryUserRepository2 = ac.getBean("memoryUserRepository", MemoryUserRepository.class);

//        when
//        then
        System.out.println(memoryUserRepository == memoryUserRepository2);
    }

}

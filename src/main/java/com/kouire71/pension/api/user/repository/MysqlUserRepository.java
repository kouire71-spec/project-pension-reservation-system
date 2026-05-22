package com.kouire71.pension.api.user.repository;

import com.kouire71.pension.api.user.domain.User;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

//@Primary
@Repository
//@RequiredArgsConstructor
public class MysqlUserRepository implements UserRepository {

//    private final EntityManager em;

    public void save(User user) {

//        em.persist(user);

    }
}

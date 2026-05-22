package com.kouire71.pension.api.user.repository;

import com.kouire71.pension.api.user.domain.User;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Primary
@Repository
public class MemoryUserRepository implements UserRepository{

    private Long sequence = 0L;

    private Map<Long, User> userMap = new HashMap<Long, User>();

    public void save(User user) {
        sequence++;
        user.setId(sequence);

        userMap.put(user.getId(), user);
    }

    public User findById(Long userId) {
        return userMap.get(userId);
    }

    public List<User> findAll() {
        return new ArrayList<>(userMap.values());
    }
}

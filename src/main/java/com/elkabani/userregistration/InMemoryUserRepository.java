package com.elkabani.userregistration;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class InMemoryUserRepository implements UserRepository {
    private final Map<String, User> users = new HashMap<>();

    @Override
    public void save(User user) {
        if (!users.containsKey(user.getEmail())) {
            System.out.println("Saving user: " + user.toString());
            users.put(user.getEmail(), user);
        }
        else
            throw new RuntimeException("User with email " + user.getEmail() + " already exists");
    }

    @Override
    public User findByEmail(String email) {
        return users.getOrDefault(email, null);
    }
}

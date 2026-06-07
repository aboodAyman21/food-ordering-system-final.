package com.example.user;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    private final Map<String, User> users = new HashMap<>();

    @PostMapping
    public User createUser(@RequestBody User user) {
        String id = "U" + (users.size() + 1);
        user.setUserId(id);
        users.put(id, user);
        return user;
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable String id) {
        return users.getOrDefault(
                id,
                new User(id, "Default User", "user@example.com")
        );
    }
}
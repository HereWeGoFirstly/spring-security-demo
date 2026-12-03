package org.example.springsecuritydemo.service;

import org.example.springsecuritydemo.dto.Role;
import org.example.springsecuritydemo.dto.User;

import java.util.List;

@org.springframework.stereotype.Service
public class Service {


    public List<Role> loadAllRoles() {
        return List.of(new Role("COMMON"),
                new Role("UNCOMMON"),
                new Role("USER"),
                new Role("ADMIN"));
    }

    public List<User> loadAllUsers() {
        return List.of(new User("Gia", new Role("COMMON")),
                new User("Jora", new Role("UNCOMMON")),
                new User("Sasha", new Role("USER")),
                new User("Admin", new Role("ADMIN")));
    }
}

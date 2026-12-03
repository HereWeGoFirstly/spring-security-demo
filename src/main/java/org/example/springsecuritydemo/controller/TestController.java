package org.example.springsecuritydemo.controller;

import org.example.springsecuritydemo.dto.Role;
import org.example.springsecuritydemo.dto.User;
import org.example.springsecuritydemo.service.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1")
public class TestController {

    private static final Logger log = LoggerFactory.getLogger(TestController.class);

    public TestController(Service service) {
        this.service = service;
    }

    private Service service;

    @GetMapping("/roles")
    public List<Role> roles() {
        log.info("GET /v1/roles");
        return service.loadAllRoles();
    }

    @GetMapping("/users")
    public List<User> users() {
        log.info("GET /v1/users");
        return service.loadAllUsers();
    }
}

package com.shop.app.userservice.controller;


import com.shop.app.userservice.dto.RegisterRequest;
import com.shop.app.userservice.dto.UserResponse;
import com.shop.app.userservice.service.UserService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
public class UserController {

    @Autowired
    UserService userService;



    @PostMapping("/api/userservice/createuser")
    public UserResponse postCreateUser(@Valid @RequestBody RegisterRequest registerRequest) {
        log.info("Start of postCreateUser :: {}", registerRequest);
        return userService.createUser(registerRequest);

    }

    @GetMapping(value = "/api/userservice/getuser",params = "email")
    public UserResponse getUser(@Valid @RequestParam String email) {
        log.info("Start of getUser :: {}", email);
        return userService.getUserByEmail(email);
    }
}

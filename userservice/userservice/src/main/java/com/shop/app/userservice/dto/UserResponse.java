package com.shop.app.userservice.dto;

import com.shop.app.userservice.entity.User;

import java.time.Instant;

public record UserResponse (String fullName, String email, Instant createdAt) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getFullName(), user.getEmail(), user.getCreatedDate());
    }
}

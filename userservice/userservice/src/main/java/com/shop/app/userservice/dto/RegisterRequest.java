package com.shop.app.userservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(@Valid @Email String email,

                              @NotBlank @Size(min = 10 , max=255)
                              String password,

                              @NotBlank @Size(max=255)
                              String fullName) {
}
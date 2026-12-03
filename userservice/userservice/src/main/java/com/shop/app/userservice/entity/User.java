package com.shop.app.userservice.entity;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="full_name",nullable = false, unique = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name="password_hash",nullable = false)
    private String password;

    @Column(name="created_at",nullable = false)
    private Instant createdDate;

    public User(String fullName, String email, String password) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.createdDate = Instant.now();
    }





}

package com.shop.app.userservice.service;

import com.shop.app.userservice.dto.RegisterRequest;
import com.shop.app.userservice.dto.UserResponse;
import com.shop.app.userservice.entity.User;
import com.shop.app.userservice.exception.EmailAlreadyExistException;
import com.shop.app.userservice.exception.UserNotFoundException;
import com.shop.app.userservice.repository.UsersRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Slf4j
public class UserService {

    @Autowired
    UsersRepository usersRepository;

    @Autowired
    PasswordEncoder passwordEncoder;


    @Transactional
    public UserResponse createUser(RegisterRequest registerRequest) {
        log.info("Start of createUser from service class :: {}", registerRequest);

        boolean isEmailExist = usersRepository.existsByEmail(registerRequest.email());
        log.info("User with email {} already exists :: {}", registerRequest.email(), isEmailExist);
        String passwordHash = passwordEncoder.encode(registerRequest.password());
        User createUser = new User(registerRequest.fullName(), registerRequest.email(), passwordHash);
        if (!isEmailExist) {
            try {
                usersRepository.saveAndFlush(createUser);
                log.info("User with email {} created successfully::", registerRequest.email());
                return UserResponse.from(createUser);
            } catch (DataIntegrityViolationException e) {
                log.error("User with email {} already exists :: {}", registerRequest.email(), registerRequest.email());
                throw new EmailAlreadyExistException("Email already exists");

            }

        } else {
            log.info("User with email {} already exists :: {}", registerRequest.email(), registerRequest.email());
            throw new EmailAlreadyExistException("Email already exists");
        }
    }


    @Transactional(readOnly = true)
    public UserResponse getUserByEmail(String email) {
        log.info("Start of getUserByEmail from service class :: {}", email);
        Optional<User> user = usersRepository.findByEmail(email);
        if (user.isPresent()) {
            return UserResponse.from(user.get());
        }else{
            log.info("User with email {} not found::", email);
            throw new UserNotFoundException("User not found with email : " + email);
        }
    }
}



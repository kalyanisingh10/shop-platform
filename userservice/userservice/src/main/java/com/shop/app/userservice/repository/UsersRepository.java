package com.shop.app.userservice.repository;

import com.shop.app.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<User,Integer> {

    boolean existsByEmail(String mail);

    Optional<User> findByEmail(String mail);
}

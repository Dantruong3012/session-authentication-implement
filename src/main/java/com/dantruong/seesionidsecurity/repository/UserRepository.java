package com.dantruong.seesionidsecurity.repository;

import com.dantruong.seesionidsecurity.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    boolean existsUsersByEmail(String email);
    Optional<User> findUserByEmail(String email);
}

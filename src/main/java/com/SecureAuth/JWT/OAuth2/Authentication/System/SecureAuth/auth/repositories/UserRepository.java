package com.SecureAuth.JWT.OAuth2.Authentication.System.SecureAuth.auth.repositories;


import com.SecureAuth.JWT.OAuth2.Authentication.System.SecureAuth.auth.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}

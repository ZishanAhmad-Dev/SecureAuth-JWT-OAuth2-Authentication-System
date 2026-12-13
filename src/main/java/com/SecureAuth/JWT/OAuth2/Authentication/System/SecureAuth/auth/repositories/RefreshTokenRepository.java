package com.SecureAuth.JWT.OAuth2.Authentication.System.SecureAuth.auth.repositories;


import com.SecureAuth.JWT.OAuth2.Authentication.System.SecureAuth.auth.entities.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, UUID> {

    Optional<RefreshToken> findByJti(String jti);
}

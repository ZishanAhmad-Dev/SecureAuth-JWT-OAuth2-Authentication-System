package com.SecureAuth.JWT.OAuth2.Authentication.System.SecureAuth.auth.payload;

public record LoginRequest(
        String email,
        String password
) {
}

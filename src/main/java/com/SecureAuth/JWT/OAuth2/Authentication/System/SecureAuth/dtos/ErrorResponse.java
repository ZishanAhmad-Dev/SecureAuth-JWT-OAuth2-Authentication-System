package com.SecureAuth.JWT.OAuth2.Authentication.System.SecureAuth.dtos;

import org.springframework.http.HttpStatus;

public record ErrorResponse(
        String message,
        HttpStatus status,
        int statusCode

) {
}

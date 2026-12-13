package com.SecureAuth.JWT.OAuth2.Authentication.System.SecureAuth.auth.services.impl;


import com.SecureAuth.JWT.OAuth2.Authentication.System.SecureAuth.auth.payload.UserDto;
import com.SecureAuth.JWT.OAuth2.Authentication.System.SecureAuth.auth.services.AuthService;
import com.SecureAuth.JWT.OAuth2.Authentication.System.SecureAuth.auth.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private  final PasswordEncoder passwordEncoder;


    @Override
    public UserDto registerUser(UserDto userDto) {
        //logic
        //verify email
        //verify password
        //default roles
        userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));


        return userService.createUser(userDto);
    }
}

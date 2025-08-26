package com.adityacode.authDemo.service;


import com.adityacode.authDemo.config.JwtConfig;
import com.adityacode.authDemo.dto.LoginRequestDto;
import com.adityacode.authDemo.dto.LoginResponseDto;
import com.adityacode.authDemo.dto.SignupResponseDto;
import com.adityacode.authDemo.entity.User;
import com.adityacode.authDemo.repository.UserRepository;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service

public class AuthService {


    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtConfig jwtConfig;

    public AuthService (UserRepository userRepository, AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder, JwtConfig jwtConfig) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
        this.jwtConfig = jwtConfig;
    }

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                loginRequestDto.getUsername(),
                loginRequestDto.getPassword())
        );
        User user = (User) authentication.getPrincipal();
        String token = jwtConfig.GenerateAcessToken(user);

        return new LoginResponseDto(token , user.getUsername());
    }

    public SignupResponseDto signup(LoginRequestDto signupRequestDto) {
        if (userRepository.findByUsername(signupRequestDto.getUsername()).isPresent()) {
            throw new IllegalArgumentException("User already exists with username: " + signupRequestDto.getUsername());
        }

        User user = userRepository.save(new User(
                signupRequestDto.getUsername(),
                passwordEncoder.encode(signupRequestDto.getPassword())
        ));

        return new SignupResponseDto(user.getId(), user.getUsername());
    }
}

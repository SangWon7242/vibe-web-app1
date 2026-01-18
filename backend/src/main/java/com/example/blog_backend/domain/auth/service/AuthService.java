package com.example.blog_backend.domain.auth.service;

import com.example.blog_backend.domain.auth.dto.AuthResponse;
import com.example.blog_backend.domain.auth.dto.LoginRequest;
import com.example.blog_backend.domain.auth.dto.RegisterRequest;
import com.example.blog_backend.domain.user.entity.Role;
import com.example.blog_backend.domain.user.entity.User;
import com.example.blog_backend.domain.user.repository.UserRepository;
import com.example.blog_backend.global.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtTokenProvider tokenProvider;
  private final AuthenticationManager authenticationManager;

  @Transactional
  public Long register(RegisterRequest request) {
    if (userRepository.existsByEmail(request.email())) {
      throw new RuntimeException("Email already exists");
    }

    User user = User.builder()
        .email(request.email())
        .password(passwordEncoder.encode(request.password()))
        .nickname(request.nickname())
        .role(Role.USER)
        .build();

    return userRepository.save(user).getId();
  }

  public AuthResponse login(LoginRequest request) {
    Authentication authentication = authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(request.email(), request.password()));

    String token = tokenProvider.createToken(authentication);
    return new AuthResponse(token);
  }
}

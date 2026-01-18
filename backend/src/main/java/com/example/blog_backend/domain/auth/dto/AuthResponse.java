package com.example.blog_backend.domain.auth.dto;

public record AuthResponse(String accessToken, String tokenType) {
  public AuthResponse(String accessToken) {
    this(accessToken, "Bearer");
  }
}

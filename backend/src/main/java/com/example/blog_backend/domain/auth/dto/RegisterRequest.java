package com.example.blog_backend.domain.auth.dto;

public record RegisterRequest(String email, String password, String nickname) {
}

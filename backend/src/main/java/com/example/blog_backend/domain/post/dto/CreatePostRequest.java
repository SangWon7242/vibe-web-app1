package com.example.blog_backend.domain.post.dto;

import java.util.List;

public record CreatePostRequest(
    String title,
    String content,
    List<String> tags) {
}

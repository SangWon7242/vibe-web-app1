package com.example.blog_backend.domain.post.dto;

import com.example.blog_backend.domain.post.entity.Post;
import com.example.blog_backend.domain.tag.entity.Tag;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public record PostResponse(
    Long id,
    String title,
    String content,
    String author,
    List<String> tags,
    LocalDateTime createdAt,
    LocalDateTime updatedAt) {
  public static PostResponse from(Post post) {
    List<String> tagNames = post.getTags().stream()
        .map(Tag::getName)
        .collect(Collectors.toList());

    return new PostResponse(
        post.getId(),
        post.getTitle(),
        post.getContent(),
        post.getUser() != null ? post.getUser().getNickname() : "Anonymous",
        tagNames,
        post.getCreatedAt(),
        post.getUpdatedAt());
  }
}

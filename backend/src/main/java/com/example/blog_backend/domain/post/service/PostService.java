package com.example.blog_backend.domain.post.service;

import com.example.blog_backend.domain.post.dto.CreatePostRequest;
import com.example.blog_backend.domain.post.dto.PostResponse;
import com.example.blog_backend.domain.post.dto.UpdatePostRequest;

import java.util.List;

public interface PostService {
  List<PostResponse> getAllPosts();

  PostResponse getPost(Long id);

  PostResponse createPost(CreatePostRequest request, String userEmail);

  PostResponse updatePost(Long id, UpdatePostRequest request, String userEmail);

  void deletePost(Long id, String userEmail);

  List<PostResponse> getPostsByTag(String tagName);

  // For init data
  long count();

  PostResponse write(String title, String content);
}

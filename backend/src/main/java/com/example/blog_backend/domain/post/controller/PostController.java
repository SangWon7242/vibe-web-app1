package com.example.blog_backend.domain.post.controller;

import com.example.blog_backend.domain.post.dto.CreatePostRequest;
import com.example.blog_backend.domain.post.dto.PostResponse;
import com.example.blog_backend.domain.post.dto.UpdatePostRequest;
import com.example.blog_backend.domain.post.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

  private final PostService postService;

  @GetMapping
  public ResponseEntity<List<PostResponse>> getAllPosts() {
    return ResponseEntity.ok(postService.getAllPosts());
  }

  @GetMapping("/{id}")
  public ResponseEntity<PostResponse> getPost(@PathVariable Long id) {
    return ResponseEntity.ok(postService.getPost(id));
  }

  @PostMapping
  public ResponseEntity<PostResponse> createPost(
      @RequestBody CreatePostRequest request,
      @AuthenticationPrincipal UserDetails userDetails) {
    PostResponse response = postService.createPost(request, userDetails.getUsername());
    return ResponseEntity.created(URI.create("/api/posts/" + response.id())).body(response);
  }

  @PutMapping("/{id}")
  public ResponseEntity<PostResponse> updatePost(
      @PathVariable Long id,
      @RequestBody UpdatePostRequest request,
      @AuthenticationPrincipal UserDetails userDetails) {
    return ResponseEntity.ok(postService.updatePost(id, request, userDetails.getUsername()));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deletePost(
      @PathVariable Long id,
      @AuthenticationPrincipal UserDetails userDetails) {
    postService.deletePost(id, userDetails.getUsername());
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/tag/{tagName}")
  public ResponseEntity<List<PostResponse>> getPostsByTag(@PathVariable String tagName) {
    return ResponseEntity.ok(postService.getPostsByTag(tagName));
  }
}

package com.example.blog_backend.domain.post.service;

import com.example.blog_backend.domain.post.dto.CreatePostRequest;
import com.example.blog_backend.domain.post.dto.PostResponse;
import com.example.blog_backend.domain.post.dto.UpdatePostRequest;
import com.example.blog_backend.domain.post.entity.Post;
import com.example.blog_backend.domain.post.repository.PostRepository;
import com.example.blog_backend.domain.tag.entity.Tag;
import com.example.blog_backend.domain.tag.repository.TagRepository;
import com.example.blog_backend.domain.user.entity.User;
import com.example.blog_backend.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PostServiceImpl implements PostService {

  private final PostRepository postRepository;
  private final UserRepository userRepository;
  private final TagRepository tagRepository;

  @Override
  public List<PostResponse> getAllPosts() {
    return postRepository.findAll().stream()
        .map(PostResponse::from)
        .collect(Collectors.toList());
  }

  @Override
  public PostResponse getPost(Long id) {
    Post post = postRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
    return PostResponse.from(post);
  }

  @Override
  @Transactional
  public PostResponse createPost(CreatePostRequest request, String userEmail) {
    User user = userRepository.findByEmail(userEmail)
        .orElseThrow(() -> new RuntimeException("User not found"));

    Post post = Post.builder()
        .title(request.title())
        .content(request.content())
        .user(user)
        .build();

    // Handle tags
    if (request.tags() != null && !request.tags().isEmpty()) {
      List<Tag> tags = getOrCreateTags(request.tags());
      tags.forEach(post::addTag);
    }

    Post savedPost = postRepository.save(post);
    return PostResponse.from(savedPost);
  }

  @Override
  @Transactional
  public PostResponse updatePost(Long id, UpdatePostRequest request, String userEmail) {
    Post post = postRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));

    // Check if user is the author
    if (!post.getUser().getEmail().equals(userEmail)) {
      throw new RuntimeException("You can only edit your own posts");
    }

    post.update(request.title(), request.content());

    // Update tags
    post.getTags().clear();
    if (request.tags() != null && !request.tags().isEmpty()) {
      List<Tag> tags = getOrCreateTags(request.tags());
      tags.forEach(post::addTag);
    }

    return PostResponse.from(post);
  }

  @Override
  @Transactional
  public void deletePost(Long id, String userEmail) {
    Post post = postRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));

    // Check if user is the author
    if (!post.getUser().getEmail().equals(userEmail)) {
      throw new RuntimeException("You can only delete your own posts");
    }

    postRepository.delete(post);
  }

  @Override
  public List<PostResponse> getPostsByTag(String tagName) {
    return postRepository.findByTagName(tagName).stream()
        .map(PostResponse::from)
        .collect(Collectors.toList());
  }

  private List<Tag> getOrCreateTags(List<String> tagNames) {
    List<Tag> tags = new ArrayList<>();
    for (String tagName : tagNames) {
      Tag tag = tagRepository.findByName(tagName)
          .orElseGet(() -> tagRepository.save(new Tag(tagName)));
      tags.add(tag);
    }
    return tags;
  }

  @Override
  public long count() {
    return postRepository.count();
  }

  @Override
  @Transactional
  public PostResponse write(String title, String content) {
    Post post = Post.builder()
        .title(title)
        .content(content)
        .user(null) // System-generated post without user
        .build();

    Post savedPost = postRepository.save(post);
    return PostResponse.from(savedPost);
  }
}

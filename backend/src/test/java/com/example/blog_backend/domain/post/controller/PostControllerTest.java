package com.example.blog_backend.domain.post.controller;

import com.example.blog_backend.domain.post.dto.PostResponse;
import com.example.blog_backend.domain.post.service.PostService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc(addFilters = false)
class PostControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockitoBean
  private PostService postService;

  @Test
  @DisplayName("모든 게시글 조회 시 성공적으로 반환되어야 함")
  void getAllPosts_ShouldReturnPostList() throws Exception {
    // Given
    PostResponse post = new PostResponse(
        1L,
        "Test Title",
        "Content",
        "Tester",
        List.of("Java", "Spring"),
        LocalDateTime.now(),
        LocalDateTime.now());
    given(postService.getAllPosts()).willReturn(List.of(post));

    // When & Then
    mockMvc.perform(get("/api/posts")
        .contentType(MediaType.APPLICATION_JSON))
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].title").value("Test Title"))
        .andExpect(jsonPath("$[0].author").value("Tester"))
        .andExpect(jsonPath("$[0].tags[0]").value("Java"));
  }

  @Test
  @DisplayName("단일 게시글 조회 시 성공적으로 반환되어야 함")
  void getPost_ShouldReturnPost() throws Exception {
    // Given
    PostResponse post = new PostResponse(
        1L,
        "Test Title",
        "Content",
        "Tester",
        List.of("Java"),
        LocalDateTime.now(),
        LocalDateTime.now());
    given(postService.getPost(1L)).willReturn(post);

    // When & Then
    mockMvc.perform(get("/api/posts/1")
        .contentType(MediaType.APPLICATION_JSON))
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.title").value("Test Title"))
        .andExpect(jsonPath("$.author").value("Tester"));
  }
}

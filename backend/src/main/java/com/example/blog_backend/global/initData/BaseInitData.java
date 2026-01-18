package com.example.blog_backend.global.initData;

import com.example.blog_backend.domain.post.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.transaction.annotation.Transactional;

@Configuration
public class BaseInitData {

  private final PostService postService;

  @Autowired
  @Lazy
  private BaseInitData self;

  public BaseInitData(PostService postService) {
    this.postService = postService;
  }

  @Bean
  public ApplicationRunner baseInitDataApplicationRunner() {
    return args -> {
      self.work1();
    };
  }

  @Transactional
  public void work1() {
    if (postService.count() > 0)
      return;

    postService.write("Spring Boot 시작하기",
        "# Spring Boot란?\n\n" +
            "Spring Boot는 스프링 기반 애플리케이션을 쉽게 만들 수 있게 해주는 프레임워크입니다.\n\n" +
            "## 주요 특징\n\n" +
            "- 독립 실행형 Spring 애플리케이션 생성\n" +
            "- 내장 Tomcat, Jetty, Undertow 지원\n" +
            "- 자동 설정 기능\n");

    postService.write("Next.js App Router 가이드",
        "# Next.js 14 App Router\n\n" +
            "App Router는 React의 최신 기능을 활용한 새로운 라우팅 패러다임입니다.\n\n" +
            "## 파일 기반 라우팅\n\n" +
            "- `app/` 디렉토리 사용\n" +
            "- 서버 컴포넌트 기본\n" +
            "- 레이아웃 중첩 지원\n");

    postService.write("JPA와 Spring Data",
        "# Spring Data JPA\n\n" +
            "Spring Data JPA는 JPA를 더 쉽게 사용할 수 있게 해주는 모듈입니다.\n\n" +
            "## Repository 패턴\n\n" +
            "```java\n" +
            "public interface UserRepository extends JpaRepository<User, Long> {\n" +
            "    Optional<User> findByEmail(String email);\n" +
            "}\n" +
            "```\n");
  }
}

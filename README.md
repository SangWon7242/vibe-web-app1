# Developer Blog

개발자 블로그 플랫폼 - Spring Boot 백엔드와 Next.js 프론트엔드로 구성된 풀스택 웹 애플리케이션

## 프로젝트 개요

개발자들이 기술 경험과 지식을 공유할 수 있는 블로그 플랫폼입니다. JWT 기반 인증, 마크다운 에디터, 태그 기반 검색 등 블로그에 필요한 핵심 기능들을 제공합니다.

## 기술 스택

### Backend

| 분류       | 기술                               |
| ---------- | ---------------------------------- |
| Framework  | Spring Boot 3.4.1                  |
| Language   | Java 21                            |
| Security   | Spring Security, JWT (jjwt 0.12.6) |
| Database   | H2 (개발), PostgreSQL (운영)       |
| ORM        | Spring Data JPA                    |
| Build Tool | Gradle                             |

### Frontend

| 분류             | 기술                    |
| ---------------- | ----------------------- |
| Framework        | Next.js 16 (App Router) |
| Language         | TypeScript              |
| Styling          | Tailwind CSS            |
| UI Library       | Shadcn UI               |
| State Management | Zustand                 |
| HTTP Client      | Axios                   |

## 프로젝트 구조

```
app1/
├── backend/                          # Spring Boot 백엔드
│   └── src/main/java/.../
│       ├── domain/                   # 도메인 계층
│       │   ├── auth/                 # 인증 (controller, dto, service)
│       │   ├── post/                 # 게시글 (controller, dto, entity, repository, service)
│       │   ├── user/                 # 사용자 (entity, repository)
│       │   ├── comment/              # 댓글 (entity, repository)
│       │   └── tag/                  # 태그 (entity, repository)
│       └── global/                   # 공통 모듈
│           ├── config/               # 설정
│           ├── security/             # 보안 (JWT, Spring Security)
│           ├── initData/             # 초기 데이터
│           └── utils/                # 유틸리티
│
└── frontend/                         # Next.js 프론트엔드
    ├── app/                          # App Router 페이지
    │   ├── page.tsx                  # 메인 (게시글 목록)
    │   ├── login/                    # 로그인
    │   ├── signup/                   # 회원가입
    │   ├── posts/[id]/               # 게시글 상세
    │   ├── write/                    # 게시글 작성
    │   └── about/                    # 소개
    ├── components/                   # 컴포넌트
    │   ├── layout/                   # 레이아웃 (Navbar)
    │   └── ui/                       # Shadcn UI 컴포넌트
    └── lib/                          # 유틸리티
        ├── api.ts                    # Axios 인스턴스
        ├── store.ts                  # Zustand 상태관리
        └── utils.ts                  # 공통 함수
```

## API 엔드포인트

### 인증 API

| Method | Endpoint         | 설명     | 인증   |
| ------ | ---------------- | -------- | ------ |
| POST   | /api/auth/signup | 회원가입 | 불필요 |
| POST   | /api/auth/login  | 로그인   | 불필요 |

### 게시글 API

| Method | Endpoint                 | 설명               | 인증   |
| ------ | ------------------------ | ------------------ | ------ |
| GET    | /api/posts               | 게시글 목록 조회   | 불필요 |
| GET    | /api/posts/{id}          | 게시글 상세 조회   | 불필요 |
| POST   | /api/posts               | 게시글 작성        | 필요   |
| PUT    | /api/posts/{id}          | 게시글 수정        | 필요   |
| DELETE | /api/posts/{id}          | 게시글 삭제        | 필요   |
| GET    | /api/posts/tag/{tagName} | 태그별 게시글 조회 | 불필요 |

## 실행 방법

### 사전 요구사항

- Java 21
- Node.js 18+
- pnpm (또는 npm)

### 백엔드 실행

```bash
cd backend
./gradlew bootRun
```

백엔드 서버: http://localhost:8080

### 프론트엔드 실행

```bash
cd frontend
pnpm install
pnpm run dev
```

프론트엔드 서버: http://localhost:3000

## 주요 기능

- JWT 기반 사용자 인증 (회원가입/로그인/로그아웃)
- 게시글 CRUD (작성/조회/수정/삭제)
- 태그 기반 게시글 분류
- 반응형 UI 디자인
- 서버 시작 시 샘플 데이터 자동 생성

## 개발 규약

- Backend: MVC 패턴, domain/global 패키지 구조
- Frontend: App Router, 서버 컴포넌트 우선, Zustand 상태관리
- API 호출: async/await, try-catch 예외처리

## 라이선스

MIT License

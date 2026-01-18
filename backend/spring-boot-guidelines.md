# 백엔드 개발 규칙

## API 설계

- RESTful 원칙을 엄격히 따름
- API 문서는 Swagger를 사용하여 작성
- 오류 응답은 통일된 형식 사용

## 데이터베이스 설계

- 개발 모드에서는 H2 데이터 베이스를 사용
- 운영 모드에서는 PostgresSQL 데이터 베이스를 사용
- 데이터베이스 스키마는 JPA를 사용하여 작성
- H2 DB로 인해 생성 된 파일은 .gitignore에 추가하여 깃허브 업로드 금지

## 테스트 수행

- 테스트는 JUnit을 사용하여 작성
- 테스트는 개발 모드에서만 수행
- MockMvc를 사용하여 컨트롤러 테스트

# 프로젝트 구조

- MVC 디자인 패턴을 사용
- domain과 global 패키지로 구분
- domain : 엔티티, 리포지토리, 서비스, dto, 컨트롤러
- global : AppConfig, security, utils

# **아래 구조를 참고하여 프로젝트를 구현**

```
domain
├── entity
├── repository
├── service
├── dto
└── controller
    └── post
    └── auth
    └── user
    └── comment
    └── tag
    └── file


global
├── config
├── security
└── utils
```

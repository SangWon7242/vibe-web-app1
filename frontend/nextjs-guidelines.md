# 프론트엔드 개발 규약

## Next.js 특정 규약

- App Router 사용(Pages Router 아님)
- 서버 컴포넌트 우선, 클라이언트 컴포넌트는 필요에 따라
- 이미지에는 next/image 컴포넌트 사용
- 폰트는 next/font로 최적화

## 상태 관리

- 클라이언트 상태: Zustand
- 폼 상태: React Hook Form

## API 호출

- API 호출은 async await를 사용하여 작성
- API 호출은 try catch를 사용하여 예외 처리

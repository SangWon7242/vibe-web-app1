import {
  Card,
  CardContent,
  CardDescription,
  CardHeader,
  CardTitle,
} from "@/components/ui/card";
import { Badge } from "@/components/ui/badge";
import { Separator } from "@/components/ui/separator";

export default function AboutPage() {
  const techStack = {
    frontend: [
      "Next.js 14",
      "TypeScript",
      "Tailwind CSS",
      "Shadcn UI",
      "Zustand",
    ],
    backend: ["Spring Boot 3", "Java 17", "Spring Security", "JWT", "JPA"],
    database: ["H2 (Dev)", "PostgreSQL (Prod)"],
    deployment: ["Vercel", "Fly.io"],
  };

  return (
    <div className="max-w-3xl mx-auto space-y-8">
      <section className="text-center py-8 space-y-4">
        <h1 className="text-4xl font-bold tracking-tight">About</h1>
        <p className="text-xl text-muted-foreground">
          개발자 블로그 프로젝트 소개
        </p>
      </section>

      <Card>
        <CardHeader>
          <CardTitle>프로젝트 소개</CardTitle>
          <CardDescription>Developer Blog</CardDescription>
        </CardHeader>
        <CardContent className="space-y-4">
          <p>
            이 블로그는 개발자들이 자신의 기술 경험과 지식을 공유할 수 있는
            플랫폼입니다. Spring Boot 백엔드와 Next.js 프론트엔드를 사용하여
            현대적인 웹 애플리케이션 아키텍처를 구현했습니다.
          </p>
          <p>
            JWT 기반 인증, 마크다운 에디터, 태그 기반 검색 등 블로그에 필요한
            핵심 기능들을 제공합니다.
          </p>
        </CardContent>
      </Card>

      <Card>
        <CardHeader>
          <CardTitle>기술 스택</CardTitle>
          <CardDescription>사용된 기술들</CardDescription>
        </CardHeader>
        <CardContent className="space-y-6">
          <div className="space-y-2">
            <h3 className="font-semibold text-sm text-muted-foreground">
              Frontend
            </h3>
            <div className="flex flex-wrap gap-2">
              {techStack.frontend.map((tech) => (
                <Badge key={tech} variant="secondary">
                  {tech}
                </Badge>
              ))}
            </div>
          </div>

          <Separator />

          <div className="space-y-2">
            <h3 className="font-semibold text-sm text-muted-foreground">
              Backend
            </h3>
            <div className="flex flex-wrap gap-2">
              {techStack.backend.map((tech) => (
                <Badge key={tech} variant="secondary">
                  {tech}
                </Badge>
              ))}
            </div>
          </div>

          <Separator />

          <div className="space-y-2">
            <h3 className="font-semibold text-sm text-muted-foreground">
              Database
            </h3>
            <div className="flex flex-wrap gap-2">
              {techStack.database.map((tech) => (
                <Badge key={tech} variant="secondary">
                  {tech}
                </Badge>
              ))}
            </div>
          </div>

          <Separator />

          <div className="space-y-2">
            <h3 className="font-semibold text-sm text-muted-foreground">
              Deployment
            </h3>
            <div className="flex flex-wrap gap-2">
              {techStack.deployment.map((tech) => (
                <Badge key={tech} variant="secondary">
                  {tech}
                </Badge>
              ))}
            </div>
          </div>
        </CardContent>
      </Card>

      <Card>
        <CardHeader>
          <CardTitle>주요 기능</CardTitle>
        </CardHeader>
        <CardContent>
          <ul className="list-disc list-inside space-y-2 text-muted-foreground">
            <li>JWT 기반 사용자 인증 (회원가입/로그인)</li>
            <li>게시글 CRUD (작성/조회/수정/삭제)</li>
            <li>마크다운 에디터 지원</li>
            <li>태그 기반 게시글 분류 및 검색</li>
            <li>댓글 시스템</li>
            <li>반응형 디자인</li>
          </ul>
        </CardContent>
      </Card>
    </div>
  );
}

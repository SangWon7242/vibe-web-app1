"use client";

import { useEffect, useState, use } from "react";
import Link from "next/link";
import { useRouter } from "next/navigation";
import { Badge } from "@/components/ui/badge";
import { Button } from "@/components/ui/button";
import { Separator } from "@/components/ui/separator";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Textarea } from "@/components/ui/textarea";
import { Skeleton } from "@/components/ui/skeleton";
import { useAuthStore } from "@/lib/store";
import api from "@/lib/api";
import {
  ArrowLeft,
  Calendar,
  User,
  MessageCircle,
  Edit,
  Trash2,
} from "lucide-react";

interface Post {
  id: number;
  title: string;
  content: string;
  author: string;
  tags: string[];
  createdAt: string;
  updatedAt: string;
}

interface Comment {
  id: number;
  content: string;
  author: string;
  createdAt: string;
}

export default function PostDetailPage({
  params,
}: {
  params: Promise<{ id: string }>;
}) {
  const { id } = use(params);
  const router = useRouter();
  const { user, isAuthenticated } = useAuthStore();

  const [post, setPost] = useState<Post | null>(null);
  const [comments, setComments] = useState<Comment[]>([]);
  const [newComment, setNewComment] = useState("");
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState("");
  const [isDeleting, setIsDeleting] = useState(false);

  useEffect(() => {
    const fetchPost = async () => {
      try {
        const response = await api.get(`/posts/${id}`);
        setPost(response.data);
        // TODO: Fetch comments when API is ready
        setComments([]);
      } catch (err) {
        console.error("Failed to load post:", err);
        setError("게시글을 불러오는데 실패했습니다.");
      } finally {
        setIsLoading(false);
      }
    };

    fetchPost();
  }, [id]);

  const formatDate = (dateString: string) => {
    if (!dateString) return "";
    return new Date(dateString).toLocaleDateString("ko-KR", {
      year: "numeric",
      month: "long",
      day: "numeric",
      hour: "2-digit",
      minute: "2-digit",
    });
  };

  const handleDelete = async () => {
    if (!confirm("정말로 이 게시글을 삭제하시겠습니까?")) return;

    setIsDeleting(true);
    try {
      await api.delete(`/posts/${id}`);
      router.push("/");
    } catch (err) {
      console.error("Failed to delete post:", err);
      alert("게시글 삭제에 실패했습니다.");
    } finally {
      setIsDeleting(false);
    }
  };

  const handleCommentSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!newComment.trim()) return;

    // TODO: Implement actual API call when comment API is ready
    const mockComment: Comment = {
      id: comments.length + 1,
      content: newComment,
      author: user?.nickname || "Anonymous",
      createdAt: new Date().toISOString(),
    };
    setComments([...comments, mockComment]);
    setNewComment("");
  };

  if (isLoading) {
    return (
      <div className="max-w-3xl mx-auto space-y-4">
        <Skeleton className="h-8 w-24" />
        <Skeleton className="h-12 w-3/4" />
        <Skeleton className="h-4 w-1/4" />
        <Skeleton className="h-64 w-full" />
      </div>
    );
  }

  if (error || !post) {
    return (
      <div className="text-center py-12">
        <p className="text-muted-foreground">
          {error || "게시글을 찾을 수 없습니다."}
        </p>
        <Button className="mt-4" asChild>
          <Link href="/">홈으로 돌아가기</Link>
        </Button>
      </div>
    );
  }

  return (
    <article className="max-w-3xl mx-auto space-y-8">
      {/* Back Button */}
      <Button variant="ghost" asChild>
        <Link href="/" className="flex items-center gap-2">
          <ArrowLeft className="h-4 w-4" />
          목록으로
        </Link>
      </Button>

      {/* Post Header */}
      <header className="space-y-4">
        <h1 className="text-3xl font-bold tracking-tight lg:text-4xl">
          {post.title}
        </h1>
        <div className="flex flex-wrap items-center gap-4 text-muted-foreground">
          <span className="flex items-center gap-1">
            <User className="h-4 w-4" />
            {post.author}
          </span>
          <span className="flex items-center gap-1">
            <Calendar className="h-4 w-4" />
            {formatDate(post.createdAt)}
          </span>
          <span className="flex items-center gap-1">
            <MessageCircle className="h-4 w-4" />
            {comments.length} 댓글
          </span>
        </div>
        <div className="flex flex-wrap gap-2">
          {post.tags?.map((tag) => (
            <Link href={`/tags/${tag}`} key={tag}>
              <Badge
                variant="secondary"
                className="cursor-pointer hover:bg-secondary/80"
              >
                {tag}
              </Badge>
            </Link>
          ))}
        </div>
      </header>

      <Separator />

      {/* Post Content */}
      <div className="prose prose-neutral dark:prose-invert max-w-none">
        <div className="whitespace-pre-wrap">{post.content}</div>
      </div>

      {/* Edit/Delete Buttons (for author) */}
      {isAuthenticated() && user?.email === post.author && (
        <>
          <Separator />
          <div className="flex gap-2">
            <Button variant="outline" asChild>
              <Link
                href={`/posts/${id}/edit`}
                className="flex items-center gap-2"
              >
                <Edit className="h-4 w-4" />
                수정
              </Link>
            </Button>
            <Button
              variant="destructive"
              className="flex items-center gap-2"
              onClick={handleDelete}
              disabled={isDeleting}
            >
              <Trash2 className="h-4 w-4" />
              {isDeleting ? "삭제 중..." : "삭제"}
            </Button>
          </div>
        </>
      )}

      <Separator />

      {/* Comments Section */}
      <section className="space-y-6">
        <h2 className="text-xl font-semibold flex items-center gap-2">
          <MessageCircle className="h-5 w-5" />
          댓글 {comments.length}개
        </h2>

        {/* Comment Form */}
        {isAuthenticated() ? (
          <form onSubmit={handleCommentSubmit} className="space-y-4">
            <Textarea
              placeholder="댓글을 작성하세요..."
              value={newComment}
              onChange={(e) => setNewComment(e.target.value)}
              rows={3}
            />
            <Button type="submit" disabled={!newComment.trim()}>
              댓글 작성
            </Button>
          </form>
        ) : (
          <Card>
            <CardContent className="py-4 text-center text-muted-foreground">
              <Link href="/login" className="text-primary hover:underline">
                로그인
              </Link>
              하시면 댓글을 작성할 수 있습니다.
            </CardContent>
          </Card>
        )}

        {/* Comments List */}
        <div className="space-y-4">
          {comments.map((comment) => (
            <Card key={comment.id}>
              <CardHeader className="pb-2">
                <div className="flex items-center justify-between">
                  <CardTitle className="text-sm font-medium">
                    {comment.author}
                  </CardTitle>
                  <span className="text-xs text-muted-foreground">
                    {formatDate(comment.createdAt)}
                  </span>
                </div>
              </CardHeader>
              <CardContent>
                <p className="text-sm">{comment.content}</p>
              </CardContent>
            </Card>
          ))}

          {comments.length === 0 && (
            <p className="text-center text-muted-foreground py-4">
              아직 댓글이 없습니다. 첫 댓글을 작성해보세요!
            </p>
          )}
        </div>
      </section>
    </article>
  );
}

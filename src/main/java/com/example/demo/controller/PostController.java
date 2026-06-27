package com.example.demo.controller;

import com.example.demo.dto.CommentDto;
import com.example.demo.dto.PostDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class PostController {

    private final List<PostDto> posts = List.of(
            new PostDto(1L, "안녕하세요", "반가워요", "2025-06-30"),
            new PostDto(2L, "안녕하세요", "반가워요", "2025-06-30")
    );

    private final List<CommentDto> comments = List.of(
            new CommentDto(3L, "네 반갑습니다", "2025-06-28", 2L),
            new CommentDto(4L, "정말로요", "2024-06-30", 2L)
    );

    @GetMapping({"/posts", "/api/posts"})
    public Map<String, List<PostDto>> getPosts() {
        return Map.of("posts", posts);
    }

    @PostMapping({"/posts", "/api/posts"})
    public Map<String, String> createPost(@RequestBody Map<String, String> request) {
        return Map.of("message", "성공적으로 등록됐습니다.");
    }

    @GetMapping({"/posts/{postId}", "/api/posts/{postId}"})
    public ResponseEntity<?> getPost(@PathVariable Long postId) {
        return posts.stream()
                .filter(post -> post.getId().equals(postId))
                .findFirst()
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(notFound()));
    }

    @GetMapping({"/posts/{postId}/comment", "/api/posts/{postId}/comment"})
    public ResponseEntity<?> getComments(@PathVariable Long postId) {
        boolean postExists = posts.stream().anyMatch(post -> post.getId().equals(postId));

        if (!postExists) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(notFound());
        }

        List<CommentDto> result = comments.stream()
                .filter(comment -> comment.getPost().equals(postId))
                .toList();

        return ResponseEntity.ok(Map.of("comments", result));
    }

    @PostMapping({"/posts/{postId}/comment", "/api/posts/{postId}/comment"})
    public ResponseEntity<?> createComment(
            @PathVariable Long postId,
            @RequestBody Map<String, String> request
    ) {
        boolean postExists = posts.stream().anyMatch(post -> post.getId().equals(postId));

        if (!postExists) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(notFound());
        }

        return ResponseEntity.ok(Map.of("message", "성공적으로 등록됐습니다."));
    }

    private Map<String, Object> notFound() {
        return Map.of(
                "status_code", 404,
                "error", "POST_NOT_FOUND",
                "message", "존재하지 않는 게시글입니다."
        );
    }
}
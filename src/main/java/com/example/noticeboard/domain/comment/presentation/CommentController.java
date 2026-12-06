package com.example.noticeboard.domain.comment.presentation;

import com.example.noticeboard.domain.comment.application.CommentService;
import com.example.noticeboard.domain.comment.presentation.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    //댓글 작성
    @PostMapping("/posts/{post-id}/comments")
    public ResponseEntity<CommentCreateResponse> create(
            @PathVariable Long postId,
            @Valid @RequestBody CommentCreateRequest request) {
        CommentCreateResponse response = commentService.commenting(request);
        return ResponseEntity.ok(response);
    }

    //댓글 조회
    @GetMapping("/posts/{title}/comment")
    public ResponseEntity<CommentGetReseponse> getComment(@PathVariable String title) {
        CommentGetResponse response = commentService.search(title);
        return ResponseEntity.ok(response);
    }

    //댓글 수정
    @PutMapping("/posts/{title}/comment/{comment-id}")
    public ResponseEntity<CommentUpdateResponse> editComment(
            @PathVariable String title,
            @PathVariable Long commentId,
            @Valid @RequestBody CommentUpdateRequest request) {
        CommentUpdateResponse response = commentService.edit(title, commentId, request);
        return ResponseEntity.ok(response);
    }

    //댓글 삭제
    @DeleteMapping("/comments")
    public ResponseEntity<Void> deleteComment(@Valid @RequestBody CommentDeleteRequest request) {
        commentService.delete(request);
        return ResponseEntity.noContent().build();
    }
}

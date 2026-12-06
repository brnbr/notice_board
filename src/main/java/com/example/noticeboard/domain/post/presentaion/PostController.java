package com.example.noticeboard.domain.post.presentaion;

import com.example.noticeboard.domain.post.application.PostService;
import com.example.noticeboard.domain.post.presentaion.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    //게시물 작성
    @PostMapping("/posts")
    public ResponseEntity<PostCreateResponse> create(@Valid @RequestBody PostCreateRequest request) {
        PostCreateResponse response = postService.posting(request);
        return ResponseEntity.ok(response);
    }

    //게시물 조회
    @GetMapping("/posts/{title}")
    public ResponseEntity<PostFindResponse> getPost(
            @PathVariable String title,
            @Valid @RequestBody PostFindRequest request
    ) {
        PostFindResponse response = postService.search(title);
        return ResponseEntity.ok(response);
    }

    //게시물 수정
    @PutMapping("/posts/{title}")
    public ResponseEntity<PostUpdateResponse> editPost(
            @PathVariable String title,
            @Valid @RequestBody PostUpdateRequest request
    ) {
        PostUpdateResponse response = postService.edit(title, request);
        return ResponseEntity.ok(response);
    }

    //게시물 삭제
    @DeleteMapping("/posts")
    public ResponseEntity<Void> deletePost(@Valid @RequestBody PostDeleteRequest request) {
        postService.delete(request);
        return ResponseEntity.noContent().build();
    }
}

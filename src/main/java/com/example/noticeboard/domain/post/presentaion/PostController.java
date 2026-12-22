package com.example.noticeboard.domain.post.presentaion;

import com.example.noticeboard.domain.post.application.PostService;
import com.example.noticeboard.domain.post.application.dto.PostCreateDto;
import com.example.noticeboard.domain.post.application.dto.PostDeleteDto;
import com.example.noticeboard.domain.post.application.dto.PostDto;
import com.example.noticeboard.domain.post.application.dto.PostUpdateDto;
import com.example.noticeboard.domain.post.presentaion.dto.*;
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
    public ResponseEntity<PostCreateResponse> create(@RequestBody PostCreateRequest request) {
        PostDto dto = postService.posting(
                new PostCreateDto(
                        request.title(),
                        request.content(),
                        request.email()
                )
        );

        PostCreateResponse response = new PostCreateResponse(
                dto.title(),
                dto.content(),
                dto.email(),
                dto.createdDate()
        );

        return ResponseEntity.ok(response);
    }

    //게시물 조회
    @GetMapping("/posts/{title}")
    public ResponseEntity<PostGetResponse> getPost(@PathVariable String title) {
        PostDto dto = postService.search(title);

        PostGetResponse response = new PostGetResponse(
                dto.title(),
                dto.content(),
                dto.email(),
                dto.createdDate()
        );

        return ResponseEntity.ok(response);
    }

    //게시물 수정
    @PutMapping("/posts/{title}")
    public ResponseEntity<PostUpdateResponse> editPost(
            @PathVariable String title,
            @RequestBody PostUpdateRequest request
    ) {
        PostDto dto = postService.edit(
                title,
                new PostUpdateDto(
                        request.title(),
                        request.content(),
                        request.password()
                )
        );

        PostUpdateResponse response = new PostUpdateResponse(
                dto.title(),
                dto.content(),
                dto.email(),
                dto.updatedDate()
        );

        return ResponseEntity.ok(response);
    }

    //게시물 삭제
    @DeleteMapping("/posts/{title}")
    public ResponseEntity<String> deletePost(
            @PathVariable String title,
            @RequestBody PostDeleteRequest request
    ) {
        postService.delete(
                title,
                new PostDeleteDto(
                        request.title(),
                        request.email(),
                        request.password()
                )
        );

        return ResponseEntity.ok("게시물이 삭제되었습니다.");
    }
}

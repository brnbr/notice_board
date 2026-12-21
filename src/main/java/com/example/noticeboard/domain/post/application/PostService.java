package com.example.noticeboard.domain.post.application;

import com.example.noticeboard.domain.post.domain.Post;
import com.example.noticeboard.domain.post.domain.PostRepository;
import com.example.noticeboard.domain.post.exception.PostErrorCode;
import com.example.noticeboard.domain.post.presentaion.dto.*;
import com.example.noticeboard.domain.user.domain.User;
import com.example.noticeboard.domain.user.domain.UserRepository;
import com.example.noticeboard.domain.user.exception.UserErrorCode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostService(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    //게시물 작성
    @Transactional
    public PostCreateResponse posting(PostCreateRequest request) {
        //userid 가져오기 - 변수명 수정했음
        User user = userRepository.findByNickname(request.writer())
                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);

        Post post = Post.create(request.title(), request.content(), user.getId(), user.getNickname());

        return PostCreateResponse.from(postRepository.save(post));
    }

    //게시물 조회
    @Transactional(readOnly = true)
    public PostGetResponse search(String title) {
        //존재 확인
        Post post = postRepository.findByTitle(title)
                .orElseThrow(PostErrorCode.POST_NOT_FOUND::toException);

        return PostGetResponse.from(post);
    }

    //게시물 수정 - 제목 중복되면/부분 일치면 어떻게 찾음? 수정하기
    @Transactional
    public PostUpdateResponse edit(String title, PostUpdateRequest request) {
        //존재 확인
        Post post = postRepository.findByTitle(title)
                .orElseThrow(PostErrorCode.POST_NOT_FOUND::toException);

        //비밀번호 확인
        User writer = userRepository.findByNickname(post.getNickname())
                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);

        writer.validatePassword(request.password());

        post.update(request.title(), request.content());

        Post updated = postRepository.save(post);

        return PostUpdateResponse.from(updated);
    }

    //게시물 삭제
    @Transactional
    public void delete(PostDeleteRequest request) {
        //존재 확인
        Post post = postRepository.findByTitle(request.title())
                .orElseThrow(PostErrorCode.POST_NOT_FOUND::toException);

        //비밀번호 확인
        User writer = userRepository.findByNickname(post.getNickname())
                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);

        writer.validatePassword(request.password());
        postRepository.delete(post);
    }
}

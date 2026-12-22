package com.example.noticeboard.domain.post.application;

import com.example.noticeboard.domain.post.application.dto.PostCreateDto;
import com.example.noticeboard.domain.post.application.dto.PostDeleteDto;
import com.example.noticeboard.domain.post.application.dto.PostDto;
import com.example.noticeboard.domain.post.application.dto.PostUpdateDto;
import com.example.noticeboard.domain.post.domain.Post;
import com.example.noticeboard.domain.post.domain.PostRepository;
import com.example.noticeboard.domain.post.exception.PostErrorCode;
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
    public PostDto posting(PostCreateDto dto) {
        //회원 확인
        User user = userRepository.findByEmail(dto.email())
                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);

        //게시물 등록
        Post post = Post.create(
                dto.title(),
                dto.content(),
                dto.email()
        );

        Post saved = postRepository.save(post);
        return PostDto.from(saved);
    }

    //게시물 조회
    @Transactional(readOnly = true)
    public PostDto search(String title) {
        Post post = postRepository.findByTitle(title)
                .orElseThrow(PostErrorCode.POST_NOT_FOUND::toException);

        return PostDto.from(post);
    }

    //게시물 수정
    @Transactional
    public PostDto edit(String title, PostUpdateDto dto) {
        Post post = postRepository.findByTitle(title)
                .orElseThrow(PostErrorCode.POST_NOT_FOUND::toException);

        User writer = userRepository.findByEmail(post.getEmail())
                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);

        if (!writer.isPasswordCorrect(dto.password())) {
            throw UserErrorCode.WRONG_PASSWORD.toException();
        }

        post.update(dto.title(), dto.content());

        return PostDto.from(postRepository.save(post));
    }

    //게시물 삭제
    @Transactional
    public void delete(String title, PostDeleteDto dto) {
        Post post = postRepository.findByTitle(title)
                .orElseThrow(PostErrorCode.POST_NOT_FOUND::toException);

        User writer = userRepository.findByEmail(post.getEmail())
                .orElseThrow(UserErrorCode.USER_NOT_FOUND::toException);

        if (!writer.isPasswordCorrect(dto.password())) {
            throw UserErrorCode.WRONG_PASSWORD.toException();
        }

        postRepository.delete(post);
    }
}

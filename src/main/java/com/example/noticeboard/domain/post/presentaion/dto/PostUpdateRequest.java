package com.example.noticeboard.domain.post.presentaion.dto;

import java.time.LocalDate;

public record PostUpdateRequest(
        String title,
        String content,
        String writer,
        String password,
        LocalDate updateDate
) { }

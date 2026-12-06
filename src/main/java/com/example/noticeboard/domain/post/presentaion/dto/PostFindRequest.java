package com.example.noticeboard.domain.post.presentaion.dto;

import java.time.LocalDate;

public record PostFindRequest(
        String title,
        String content,
        String author,
        LocalDate createdDate
) { }

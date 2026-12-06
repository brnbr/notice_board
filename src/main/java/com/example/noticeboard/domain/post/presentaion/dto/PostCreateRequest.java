package com.example.noticeboard.domain.post.presentaion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record PostCreateRequest(
        @NotBlank
        @Size(min = 1, max = 50)
        String title,

        @NotBlank
        @Size(min = 1)
        String content,

        @NotBlank
        String writer,

        @NotBlank
        LocalDate createdDate
) { }

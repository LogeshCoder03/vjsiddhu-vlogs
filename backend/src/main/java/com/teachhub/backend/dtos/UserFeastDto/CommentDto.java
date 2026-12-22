package com.teachhub.backend.dtos.UserFeastDto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommentDto {
    private Long id;
    private Long likes;
    private String comment;
    private LocalDateTime createdAt;
    private String username;
}
package com.teachhub.backend.dtos.PostsDto;

import com.teachhub.backend.dtos.UserFeastDto.CommentDto;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.lang.reflect.Array;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Data
@AllArgsConstructor
public class ResponsePostDto {
    private Long id;
    private String title;
    private String content;
    private Long totalLikes;
    private String username;
    private LocalDateTime createdAt;
    private ArrayList<CommentDto> comments;
}

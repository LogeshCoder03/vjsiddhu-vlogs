package com.teachhub.backend.dtos.PostsDto;

import com.teachhub.backend.dtos.UserFeastDto.CommentDto;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RequestPostDto {
    @NotNull
    private String title;
    @NotNull
    private String content;
    @NotNull
    private List<CommentDto> comments;
}

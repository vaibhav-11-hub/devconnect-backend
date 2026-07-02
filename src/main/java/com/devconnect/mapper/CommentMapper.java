package com.devconnect.mapper;

import com.devconnect.dto.CommentDTO;
import com.devconnect.entity.Comment;
import org.springframework.stereotype.Component;

@Component
public class CommentMapper {

    public CommentDTO toDTO(Comment comment){
        return CommentDTO.builder()
                .id(comment.getId())
                .content(comment.getContent())
                .createdAt(comment.getCreatedAt())
                .username(comment.getUser().getUsername())
                .userId(comment.getUser().getId())
                .build();
    }


}

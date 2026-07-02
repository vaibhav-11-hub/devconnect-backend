package com.devconnect.mapper;


import com.devconnect.dto.PostDTO;
import com.devconnect.entity.Post;
import org.springframework.stereotype.Component;

@Component
public class PostMapper {


    public PostDTO toDTO(Post post,Long likeCount,boolean likedByCurrentUser){

        return PostDTO.builder()
                .id(post.getId())
                .content(post.getContent())
                .createdAt(post.getCreatedAt())
                .updatedAt(post.getUpdatedAt())
                .username(post.getUser().getUsername())
                .userId(post.getUser().getId())
                .likeCount(likeCount)
                .likedByCurrentUser(likedByCurrentUser)
                .build();
    }

}

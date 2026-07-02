package com.devconnect.service;


import com.devconnect.dto.CommentDTO;
import com.devconnect.dto.CreateCommentDTO;
import com.devconnect.entity.Comment;
import com.devconnect.entity.Post;
import com.devconnect.entity.User;
import com.devconnect.exception.ResourceNotFoundException;
import com.devconnect.mapper.CommentMapper;
import com.devconnect.repository.CommentRepository;
import com.devconnect.repository.PostRepository;
import com.devconnect.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final CommentMapper commentMapper;

    public List<CommentDTO> getCommentsByPost(Long postId){
        return commentRepository.findByPostIdOrderByCreatedAtAsc(postId)
                .stream()
                .map(commentMapper::toDTO)
                .toList();

    }

    public CommentDTO addComment(CreateCommentDTO dto){
        User user=userRepository.findById(dto.getUserId())
                .orElseThrow(()->new ResourceNotFoundException("User not found with id: " +dto.getUserId()));
        Post post =postRepository.findById(dto.getPostId())
                .orElseThrow(()->new ResourceNotFoundException("Post not found wiht id:"+ dto.getPostId()));

        Comment comment=Comment.builder()
                .content(dto.getContent())
                .user(user)
                .post(post)
                .build();

        Comment saved=commentRepository.save(comment);
        return commentMapper.toDTO(saved);
    }

    public void deleteComment(Long commentId){
        Comment comment= commentRepository.findById(commentId)
                .orElseThrow(()->new ResourceNotFoundException("comment not found with id: "+ commentId));
        commentRepository.delete(comment);
    }
}

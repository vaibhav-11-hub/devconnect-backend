package com.devconnect.service;


import com.devconnect.dto.CreatePostDTO;
import com.devconnect.dto.PostDTO;
import com.devconnect.entity.Post;
import com.devconnect.entity.User;
import com.devconnect.exception.ResourceNotFoundException;
import com.devconnect.mapper.PostMapper;
import com.devconnect.repository.LikeRepository;
import com.devconnect.repository.PostRepository;
import com.devconnect.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {


    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final LikeRepository likeRepository;
    private final PostMapper postMapper;

    @Transactional
    public List<PostDTO> getAllPosts(Long currentUserId){
        return postRepository.findAll()
                .stream()
                .map(post -> {
                    long likeCount=likeRepository.countByPostId(post.getId());
                    boolean liked=currentUserId !=null &&
                            likeRepository.existsByUserIdAndPostId(currentUserId,post.getId());
                    return postMapper.toDTO(post,likeCount,liked);
                })
                .toList();
    }

    @Transactional
    public List<PostDTO> getPostsByUser(Long userId,Long currentUserId) {
        return postRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(post -> {
                    long likecount=likeRepository.countByPostId(post.getId());
                    boolean liked=currentUserId != null &&
                            likeRepository.existsByUserIdAndPostId(currentUserId,post.getId());
                    return postMapper.toDTO(post,likecount,liked);
                })
                .toList();
    }

    public PostDTO createPost(CreatePostDTO dto){
        User user= userRepository.findById(dto.getUserId())
                .orElseThrow(() ->new  ResourceNotFoundException("user not found with id: "+ dto.getUserId()));
        Post post=Post.builder()
                .content(dto.getContent())
                .user(user)
                .build();
        Post saved= postRepository.save(post);
        return postMapper.toDTO(saved,0L,false);

    }


    public void deletePost(Long postId) {
        Post post=postRepository.findById(postId)
                .orElseThrow(()->new ResourceNotFoundException("post not found with id: " +postId));
        postRepository.delete(post);
    }
}

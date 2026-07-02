package com.devconnect.service;


import com.devconnect.entity.Like;
import com.devconnect.entity.Post;
import com.devconnect.entity.User;
import com.devconnect.exception.ResourceNotFoundException;
import com.devconnect.repository.LikeRepository;
import com.devconnect.repository.PostRepository;
import com.devconnect.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LikeService {

    private final LikeRepository likeRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    @Transactional
    public boolean togglelike(Long userId,Long postId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("user not found with id: " + userId));
        Post post=postRepository.findById(postId)
                .orElseThrow(()->new ResourceNotFoundException("post not found wiht id: "+ postId));

        if (likeRepository.existsByUserIdAndPostId(userId,postId)){
            likeRepository.deleteByUserIdAndPostId(userId,postId);
            return false;
        }
        else {
            Like like=Like.builder()
                    .user(user)
                    .post(post)
                    .build();
            likeRepository.save(like);
            return true;
        }

    }
    public long getLikeCount(Long postId){
        return likeRepository.countByPostId(postId);
    }
}

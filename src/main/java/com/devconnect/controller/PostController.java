package com.devconnect.controller;


import com.devconnect.dto.CreatePostDTO;
import com.devconnect.dto.PostDTO;
import com.devconnect.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {


    private final PostService postService;

    @GetMapping
    public ResponseEntity<List<PostDTO>> getAllPosts(
            @RequestParam(required = false) Long currentUserId){
        return ResponseEntity.ok(postService.getAllPosts(currentUserId));
    }

    @GetMapping("/user/user/{userId}")
    public ResponseEntity<List<PostDTO>> getPostsByUser(
            @PathVariable Long userId,
            @RequestParam (required = false) Long currentUserId){
        return ResponseEntity.ok(postService.getPostsByUser(userId,currentUserId));
    }

    @PostMapping
    public ResponseEntity<PostDTO> createPost(@RequestBody CreatePostDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(postService.createPost(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id){
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}

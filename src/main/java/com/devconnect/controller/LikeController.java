package com.devconnect.controller;


import com.devconnect.service.LikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/likes")
@RequiredArgsConstructor
public class LikeController {


    private final LikeService likeService;

    @PostMapping
    public ResponseEntity<Boolean> toggleLike(
            @RequestParam Long userId,
            @RequestParam Long postId){
        boolean liked=likeService.togglelike(userId,postId);
        return ResponseEntity.ok(liked);
    }

    @GetMapping("/count/{postId}")
    public ResponseEntity<Long> getLikeCount(@PathVariable Long postId){
        return ResponseEntity.ok(likeService.getLikeCount(postId));
    }
}

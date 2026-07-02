package com.devconnect.controller;


import com.devconnect.dto.CommentDTO;
import com.devconnect.dto.CreateCommentDTO;
import com.devconnect.service.CommentService;
import com.devconnect.service.LikeService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {


    private final CommentService commentService;

    @GetMapping("/post/{postId}")
    public ResponseEntity<List<CommentDTO>> getCommentsByPost(@PathVariable Long postId){
        return ResponseEntity.ok(commentService.getCommentsByPost(postId));

    }

    @PostMapping
    public ResponseEntity<CommentDTO> addComment(@RequestBody CreateCommentDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(commentService.addComment(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id){
        commentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }
}

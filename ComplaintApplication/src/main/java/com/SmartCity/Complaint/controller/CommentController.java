package com.SmartCity.Complaint.controller;

import com.SmartCity.Complaint.exception.DataValidationException;
import com.SmartCity.Complaint.model.CommentRequest;
import com.SmartCity.Complaint.model.CommentResponse;
import com.SmartCity.Complaint.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping("/comment/add")
    public ResponseEntity<String> addComment(@RequestBody CommentRequest commentRequest) throws DataValidationException {
        Long commentId= commentService.addComment(commentRequest);
        return ResponseEntity.ok("Comment is added with id:"+commentId);
    }
    @PutMapping("/comment/update/{id}")
    public ResponseEntity<String> updateComment(@PathVariable("id") int id,@RequestBody CommentRequest commentRequest) throws DataValidationException {
        commentService.updateComment(id,commentRequest);
        return ResponseEntity.ok("Comment updated successfully");
    }
    @DeleteMapping("/comment/delete/{id}")
    public ResponseEntity<String> deleteCommentById(@PathVariable("id") int id){
        commentService.deleteCommentById(id);
        return ResponseEntity.ok("Comment deleted Successfully");
    }
    @GetMapping("/comment/{id}")
    public ResponseEntity<CommentResponse> fetchCommentById(@PathVariable("id") int id){
        CommentResponse commentResponse=commentService.getCommentById(id);
        return ResponseEntity.ok(commentResponse);
    }



}

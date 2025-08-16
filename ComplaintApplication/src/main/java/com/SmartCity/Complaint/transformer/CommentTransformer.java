package com.SmartCity.Complaint.transformer;

import com.SmartCity.Complaint.entity.Comment;
import com.SmartCity.Complaint.entity.Complaint;
import com.SmartCity.Complaint.model.CommentRequest;
import com.SmartCity.Complaint.model.CommentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.Instant;

@Component
public class CommentTransformer {


    public Comment transform(CommentRequest commentRequest, String commenterName, Complaint complaint) {
        if(commentRequest==null)
            return null;
        return Comment.builder()
                .commenterId((long) commentRequest.getCommenterId())
                .commenterName(commenterName)
                .commentText(commentRequest.getCommentText())
                .createdAt(Timestamp.from(Instant.now()))
                .complaint(complaint).build();
    }
    public CommentResponse transform(Comment comment){
        if (comment==null)
            return null;
        return CommentResponse.builder()
                .commentId(comment.getCommentId())
                .commenterId(comment.getCommenterId())
                .commenterName(comment.getCommenterName())
                .commentText(comment.getCommentText())
                .build();
    }
}

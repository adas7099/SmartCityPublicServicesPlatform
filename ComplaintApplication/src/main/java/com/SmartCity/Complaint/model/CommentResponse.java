package com.SmartCity.Complaint.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CommentResponse {
    private Long commentId;
    private Long commenterId;
    private String commenterName;
    private String commentText;
    private ComplaintResponse complaintResponse;

}

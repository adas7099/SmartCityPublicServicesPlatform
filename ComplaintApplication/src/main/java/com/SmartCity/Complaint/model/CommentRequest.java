package com.SmartCity.Complaint.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CommentRequest {
    @Min(1)
    @NotNull
    private Integer commenterId;
    @NotBlank(message = "Comment cannot be blank")
    private String commentText;
    @Min(1)
    @NotNull
    private Integer coplaintId;
}

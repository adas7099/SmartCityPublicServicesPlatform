package com.SmartCity.Complaint.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ComplaintResponse {

    private Long complaintId;
    //complainantId is who make the complain(must be citizen)
    private Long complainantId;
    private String complainantName;
    private Long deptId;
    private String deptName;
    private String title;
    private String description;
    private String status;
}

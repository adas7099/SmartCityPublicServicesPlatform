package com.SmartCity.Complaint.transformer;

import com.SmartCity.Complaint.entity.Complaint;
import com.SmartCity.Complaint.exception.DataValidationException;
import com.SmartCity.Complaint.model.ComplaintRequest;
import com.SmartCity.Complaint.model.ComplaintResponse;
import com.SmartCity.Complaint.model.ErrorData;
import com.SmartCity.Complaint.model.enums.StatusEnum;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;

@Service
public class ComplaintTransformer {


    public Complaint transform(ComplaintRequest complaintRequest, String complainantName, String deptName) throws DataValidationException {
        if(complaintRequest==null)
            return null;
        return Complaint.builder()
                .title(complaintRequest.getTitle())
                .description(complaintRequest.getDescription())
                .status(getValidStatus(complaintRequest.getStatus()))
                .createdAt(Timestamp.from(Instant.now()))
                .deptId((long) complaintRequest.getDeptId())
                .deptName(deptName)
                .complainantId((long) complaintRequest.getComplainantId())
                .complainantName(complainantName)
                .build();
    }

    public StatusEnum getValidStatus(String status) throws DataValidationException {
       try {
          return StatusEnum.valueOf(status.toUpperCase());
       }
       catch (IllegalArgumentException ex){
           throw new DataValidationException(List.of(ErrorData.builder().field("status").message("Status ->"+status+" is not allowed").build()),"Error while adding/updating Complaint");

       }

    }


    public ComplaintResponse transform(Complaint complaint) {
        if(complaint ==null)
            return null;
        return ComplaintResponse.builder()
                .complaintId(complaint.getComplaintId())
                .complainantId(complaint.getComplainantId())
                .deptId(complaint.getDeptId())
                .deptName(complaint.getDeptName())
                .title(complaint.getTitle())
                .description(complaint.getDescription())
                .status(complaint.getStatus().getValue()).build();
    }
}

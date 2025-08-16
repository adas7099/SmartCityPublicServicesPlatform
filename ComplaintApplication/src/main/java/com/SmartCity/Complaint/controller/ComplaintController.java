package com.SmartCity.Complaint.controller;

import com.SmartCity.Complaint.exception.DataValidationException;
import com.SmartCity.Complaint.model.CommentResponse;
import com.SmartCity.Complaint.model.ComplaintRequest;
import com.SmartCity.Complaint.model.ComplaintResponse;
import com.SmartCity.Complaint.service.CommentService;
import com.SmartCity.Complaint.service.ComplaintService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;


    @PostMapping("/complaint/add")
    public ResponseEntity<String> addComplaint(@RequestBody ComplaintRequest complaintRequest) throws DataValidationException {
        long complaintId=complaintService.addComplaint(complaintRequest);
        return ResponseEntity.ok("Complaint Registered successfully with Id:"+complaintId);
    }
    @PutMapping("/complaint/update/{id}")
    public ResponseEntity<String> updateComplaint(@PathVariable int id, @RequestBody ComplaintRequest complaintRequest) throws DataValidationException {
        complaintService.updateComplaint(id,complaintRequest);
        return ResponseEntity.ok("Complaint updated successfully");
    }
    @PutMapping("/complaint/updateStatus/")
    public ResponseEntity<String> updateStatus(@RequestParam("complaintId") int complaintId,@RequestParam("status")String status) throws DataValidationException {
        complaintService.updateComplaintStatus(complaintId,status);
        return ResponseEntity.ok("Complaint with id "+complaintId+" is updated with status->"+status);
    }
    @DeleteMapping("/complaint/delete/{id}")
    public ResponseEntity<String> deleteComplaintById(@PathVariable("id") int id){
        complaintService.deleteComplaintById(id);
        return ResponseEntity.ok("Complaint is deleted with Id:"+id);
    }
    @GetMapping("/complaint/{id}")
    public ResponseEntity<ComplaintResponse> getComplaintById(@PathVariable("id") int id){
        ComplaintResponse complaintResponse=complaintService.getComplaintById(id);
        return ResponseEntity.ok(complaintResponse);

    }
    @GetMapping("/complaint/complainantId/{complainantId}")
    public ResponseEntity<List<ComplaintResponse>> getComplaintsByComplainantId(@PathVariable("complainantId") int complainantId){
        List<ComplaintResponse> complaintResponseList=complaintService.getComplaintByComplainantId(complainantId);
        return ResponseEntity.ok(complaintResponseList);

    }
    @GetMapping("/complaint/deptId/{deptId}")
    public ResponseEntity<List<ComplaintResponse>> getComplaintsByDeptId(@PathVariable("deptId") int deptId){
        List<ComplaintResponse> complaintResponseList=complaintService.getComplaintByDeptId(deptId);
        return ResponseEntity.ok(complaintResponseList);
    }
    @GetMapping("/complaint/allComments/{id}")
    public ResponseEntity<List<CommentResponse>> fetchAllCommentsByComplaintId(@PathVariable("id") int id){
        List<CommentResponse> commentResponses=complaintService.getCommentsByComplainId(id);
        return ResponseEntity.ok(commentResponses);
    }
}

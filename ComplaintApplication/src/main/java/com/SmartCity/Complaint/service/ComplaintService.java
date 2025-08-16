package com.SmartCity.Complaint.service;

import com.SmartCity.Complaint.adaptor.CitizenAdaptor;
import com.SmartCity.Complaint.adaptor.DepartmentAdaptor;
import com.SmartCity.Complaint.entity.Complaint;
import com.SmartCity.Complaint.exception.DataValidationException;
import com.SmartCity.Complaint.model.*;
import com.SmartCity.Complaint.repository.ComplaintRepository;
import com.SmartCity.Complaint.transformer.CommentTransformer;
import com.SmartCity.Complaint.transformer.ComplaintTransformer;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

@Service
public class ComplaintService {
    @Autowired
    private ComplaintRepository complaintRepository;
    @Autowired
    private ComplaintTransformer complaintTransformer;

    @Autowired
    private CommentTransformer commentTransformer;

    @Autowired
    private CitizenAdaptor citizenAdaptor;

    @Autowired
    private DepartmentAdaptor departmentAdaptor;

    public Long addComplaint(ComplaintRequest complaintRequest) throws DataValidationException {
        String complainantName=getComplainantName(complaintRequest.getComplainantId());
        String deptName=getDeptName(complaintRequest.getDeptId());

        Complaint complaint= complaintTransformer.transform(complaintRequest,complainantName,deptName);
        complaint=complaintRepository.save(complaint);
        return complaint!=null?complaint.getComplaintId():0;
    }
    public void updateComplaint(int complaintId,ComplaintRequest complaintRequest) throws DataValidationException {
        Complaint complaint=complaintRepository.findById((long) complaintId)
                .orElseThrow(()-> new NoSuchElementException("No Complaint found with id:"+complaintId));
        String complainantName;
        if(!Objects.equals(complaint.getComplainantId(),(long) complaintRequest.getComplainantId())){
             complainantName=getComplainantName(complaintRequest.getComplainantId());
        }
        else {
             complainantName=complaint.getComplainantName();
        }
        String deptName;
        if(!Objects.equals(complaint.getDeptId(),(long) complaintRequest.getDeptId())){
             deptName=getDeptName(complaintRequest.getDeptId());
        }
        else {
            deptName=complaint.getDeptName();
        }
        Complaint complaintToUpdate=complaintTransformer.transform(complaintRequest,complainantName,deptName);
        complaintToUpdate.setComplaintId((long) complaintId);
        complaintRepository.save(complaintToUpdate);
    }
    public void deleteComplaintById(int complaintId){
        Complaint complaint=complaintRepository.findById((long) complaintId)
                .orElseThrow(()-> new NoSuchElementException("No Found Complaint found with id:"+complaintId));
        complaintRepository.delete(complaint);
    }
    public void updateComplaintStatus(int complaintId,String status) throws DataValidationException {
        Complaint complaint=complaintRepository.findById((long) complaintId)
                .orElseThrow(()-> new NoSuchElementException("No Found Complaint found with id:"+complaintId));
        complaint.setStatus(complaintTransformer.getValidStatus(status));
        complaintRepository.save(complaint);
    }
    private String getComplainantName(int complainantId) throws DataValidationException {
        CitizenResponse complainantCitizenResponse=citizenAdaptor.callForRetrieveCitizen(complainantId);
        if(complainantCitizenResponse==null){
            throw new DataValidationException(List.of(ErrorData.builder().field("complainantId").message("ComplainantId is not present as citizen, id:"+complainantId).build()),"Error while adding complaint");
        }
        return getCitizenName(complainantCitizenResponse);

    }
    private String getDeptName(int deptId) throws DataValidationException {
        DepartmentResponse departmentResponse= departmentAdaptor.getDept(deptId);
        if(departmentResponse==null){
            throw new DataValidationException(List.of(ErrorData.builder().field("deptId").message("Department is not present with id"+deptId).build()),"Error while adding/update complaint");
        }
        return departmentResponse.getDeptName();
    }
    private String getCitizenName(CitizenResponse CitizenResponse){
        if(CitizenResponse!=null){
            return CitizenResponse.getFirstName()+" "+
                    (StringUtils.isNotBlank(CitizenResponse.getMidName())?(CitizenResponse.getMidName()+" "):"")
                    +CitizenResponse.getLastName();
        }
        return "";
    }

    public ComplaintResponse getComplaintById(int complaintId){
        Complaint complaint=complaintRepository.findById((long) complaintId)
                .orElseThrow(()-> new NoSuchElementException("No Found Complaint found with id:"+complaintId));
        return complaintTransformer.transform(complaint);
    }
    public List<ComplaintResponse> getComplaintByDeptId(int deptId){
        List<Complaint> complaintList=complaintRepository.findByDeptId(deptId);
        List<ComplaintResponse> complaintResponseList=new ArrayList<>();
        if(complaintList!=null && !complaintList.isEmpty()){
            complaintResponseList=complaintList.stream().map(complaint -> complaintTransformer.transform(complaint)).toList();
        }
        return complaintResponseList;
    }
    public List<ComplaintResponse> getComplaintByComplainantId(int complainantId){
        List<Complaint> complaintList=complaintRepository.findByComplainantId(complainantId);
        List<ComplaintResponse> complaintResponseList=new ArrayList<>();
        if(complaintList!=null && !complaintList.isEmpty()){
            complaintResponseList=complaintList.stream().map(complaint -> complaintTransformer.transform(complaint)).toList();
        }
        return complaintResponseList;
    }
    public List<CommentResponse> getCommentsByComplainId(int complaintId){
        Complaint complaint=complaintRepository.findById((long) complaintId)
                .orElseThrow(()-> new NoSuchElementException("No Complaint found with id:"+complaintId));
        List<CommentResponse> commentResponses;
        if(complaint!=null && !CollectionUtils.isEmpty(complaint.getComments())){
            commentResponses=complaint.getComments().stream().map(comment -> commentTransformer.transform(comment)).toList();
        }
        else {
            commentResponses=new ArrayList<>();
        }
        return commentResponses;
    }
}

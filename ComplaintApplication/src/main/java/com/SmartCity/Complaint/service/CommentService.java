package com.SmartCity.Complaint.service;

import com.SmartCity.Complaint.adaptor.CitizenAdaptor;
import com.SmartCity.Complaint.entity.Comment;
import com.SmartCity.Complaint.entity.Complaint;
import com.SmartCity.Complaint.exception.DataValidationException;
import com.SmartCity.Complaint.model.*;
import com.SmartCity.Complaint.repository.CommentRepository;
import com.SmartCity.Complaint.repository.ComplaintRepository;
import com.SmartCity.Complaint.transformer.CommentTransformer;
import com.SmartCity.Complaint.transformer.ComplaintTransformer;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private CommentTransformer commentTransformer;

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private ComplaintTransformer complaintTransformer;


    @Autowired
    private CitizenAdaptor citizenAdaptor;

    public Long addComment(CommentRequest commentRequest) throws DataValidationException {
        Complaint complaint =complaintRepository.findById((long) commentRequest.getCoplaintId())
                .orElseThrow(()-> new NoSuchElementException(" No complaint found with id:"+commentRequest.getCommenterId()));
        String commenterName=getCommenterName(commentRequest.getCommenterId());
        Comment comment= commentTransformer.transform(commentRequest,commenterName,complaint);
        comment=commentRepository.save(comment);
        return comment.getCommentId();
    }
    public void updateComment(int commentId,CommentRequest commentRequest) throws DataValidationException {
        Comment comment=commentRepository.findById((long) commentId)
                .orElseThrow(()-> new NoSuchElementException("No Comment found with id :"+commentId));
        Complaint complaint;
        if(comment.getComplaint()==null || !Objects.equals(comment.getComplaint().getComplaintId(),(long) commentRequest.getCoplaintId())){
            complaint =complaintRepository.findById((long) commentRequest.getCoplaintId())
                    .orElseThrow(()-> new NoSuchElementException("No complaint found with id:"+commentRequest.getCommenterId()));
        }
        else{
            complaint=comment.getComplaint();
        }
        String commenterName;
        if(comment.getCommenterId()!=null && !Objects.equals(comment.getCommenterId(),(long)commentRequest.getCommenterId())){
            commenterName=getCommenterName(commentRequest.getCommenterId());
        }
        else {
            commenterName=comment.getCommenterName();
        }
        Comment commentToUpdate=commentTransformer.transform(commentRequest,commenterName,complaint);
        commentToUpdate.setCommentId((long) commentId);
        commentRepository.save(commentToUpdate);
    }
    public void deleteCommentById(int commentId){
        Comment comment=commentRepository.findById((long) commentId)
                .orElseThrow(()-> new NoSuchElementException("No Comment found with id :"+commentId));
        commentRepository.delete(comment);
    }
    private String getCommenterName(int commenterId) throws DataValidationException {
        CitizenResponse commenterCitizenResponse=citizenAdaptor.callForRetrieveCitizen(commenterId);
        if(commenterCitizenResponse==null){
            throw new DataValidationException(List.of(ErrorData.builder().field("commenterId").message("CommenterId is not present as citizen, id:"+commenterId).build()),"Error while adding complaint");
        }
        return getCitizenName(commenterCitizenResponse);

    }
    private String getCitizenName(CitizenResponse CitizenResponse){
        if(CitizenResponse!=null){
            return CitizenResponse.getFirstName()+" "+
                    (StringUtils.isNotBlank(CitizenResponse.getMidName())?(CitizenResponse.getMidName()+" "):"")
                    +CitizenResponse.getLastName();
        }
        return "";
    }

    public CommentResponse getCommentById(int commentId){
        Comment comment=commentRepository.findById((long) commentId)
                .orElseThrow(()-> new NoSuchElementException("No Comment found with id :"+commentId));

        CommentResponse commentResponse= commentTransformer.transform(comment);
        ComplaintResponse complaintResponse=complaintTransformer.transform(comment.getComplaint());
        commentResponse.setComplaintResponse(complaintResponse);
        return commentResponse;
    }
}

package com.SmartCity.Complaint.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

//Comment: id, complaintId, commenterName, commentText, createdAt

@Data
@Entity
@Table(name = "Comment")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Comment {

    @Id
    @Column(name ="commentId")
    @GeneratedValue(strategy =  GenerationType.AUTO)
    private Long commentId;

    @Column(name = "commenterId")
    private Long commenterId;

    @Column(name = "commenterName")
    private String commenterName;

    @Column(name = "commentText")
    private String commentText;

    @Column(name = "createdAt")
    private Timestamp createdAt;

    @ManyToOne
    @JoinColumn(name = "coplaintId")
    private Complaint complaint;
}

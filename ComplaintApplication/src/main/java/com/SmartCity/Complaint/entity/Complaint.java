package com.SmartCity.Complaint.entity;

import com.SmartCity.Complaint.model.enums.StatusEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Checks;

import java.sql.Timestamp;
import java.util.List;

// Complaint: id, title, description, status (enum: OPEN, IN_PROGRESS, RESOLVED), createdAt
@Data
@Entity
@Table(name = "Complaint")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Complaint {
    @Id
    @Column(name = "coplaintId")
    @GeneratedValue(strategy =  GenerationType.AUTO)
    private Long complaintId;

    @Column(name = "title")
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private StatusEnum status;

    @Column(name = "createdAt")
    private Timestamp createdAt;

    @Column(name ="deptId")
    private Long deptId;

    @Column(name ="deptName")
    private String deptName;

    //complainantId is who make the complain(must be citizen)
    @Column(name = "complainantId")
    private Long complainantId;

    @Column(name = "complainantName")
    private String complainantName;

    @OneToMany
    List<Comment> comments;

}

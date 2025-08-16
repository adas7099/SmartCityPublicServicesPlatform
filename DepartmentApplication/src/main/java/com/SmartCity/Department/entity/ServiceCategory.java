package com.SmartCity.Department.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//ServiceCategory: id, name (Electricity Bill, Road Complaint, etc.)
@Data
@Entity
@Table(name = "ServiceCategory")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ServiceCategory {

    @Id
    @Column(name = "serviceCategoryId")
    @GeneratedValue(strategy =  GenerationType.AUTO)
    private Long serviceCategoryId;

    @Column(name="serviceCategoryName")
    private String serviceCategoryName;

    @ManyToOne
    @JoinColumn(name = "deptId")
    private Department department;
}

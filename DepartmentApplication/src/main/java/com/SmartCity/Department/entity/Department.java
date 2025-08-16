package com.SmartCity.Department.entity;

import com.SmartCity.Department.model.enums.DepartmentType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

//Department: id, name, type (enum), head, contactEmail
@Data
@Entity
@Table(name = "Department"
    ,uniqueConstraints = @UniqueConstraint(columnNames = {"deptName"}))
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Department {

    @Id
    @Column(name="deptId")
    @GeneratedValue(strategy =  GenerationType.AUTO)
    private Long deptId;

    @Column(name= "deptName")
    private String deptName;

    @Column(name="deptType")
    @Enumerated(EnumType.STRING)
    private DepartmentType deptType;

    @Column(name="headName")
    private String headName;

    @Column(name="headCitizenId")
    private Long headCitizenId;

    @Email
    @Column(name="contactEmail")
    private String contactEmail;

    @OneToMany
    private List<ServiceCategory> serviceCategoryList;
}

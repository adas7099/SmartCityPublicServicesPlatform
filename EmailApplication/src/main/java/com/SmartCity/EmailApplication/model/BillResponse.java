package com.SmartCity.EmailApplication.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BillResponse {
    private Long billId;
    private Long deptId;
    private String deptType;
    private String deptName;
    private String citizenEmailId;
    private String fullAddress;
    private Long citizenId;
    private String citizenName;
    private String month;
    private String consumerNo;
    private String amount;
    private String status;
    private LocalDate dueDate;
}

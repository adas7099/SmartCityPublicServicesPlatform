package com.SmartCity.UtilityBilling.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BillRequest {
    private int deptId;
    private int citizenId;
    private String consumerNo;
    private int month;
    private double amount;
    private String status;
    private LocalDate dueDate;
    private int paymentId;
}

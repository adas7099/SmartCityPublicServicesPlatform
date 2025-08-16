package com.SmartCity.UtilityBilling.entity;

import com.SmartCity.UtilityBilling.model.enums.BillStatusEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Locale;

//Bill: id,deptId,citizenId, consumerNo, month, amount, status (PAID, UNPAID), dueDate

@Data
@Entity
@Table(name = "Bill")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Bill {
    @Id
    @Column(name = "billId")
    @GeneratedValue(strategy =  GenerationType.AUTO)
    private Long billId;

    @Column(name="deptId")
    private Long deptId;

    @Column(name = "citizenId")
    private Long citizenId;

    @Column(name = "citizenName")
    private String citizenName;

    @Column(name= "consumerNo")
    @Size(min = 7,max = 7)
    private String consumerNo;

    @Column(name= "month")
    @Min(1) @Max(12)
    private int month;

    @Column(name = "amount")
    private double amount;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private BillStatusEnum status;

    @Column(name = "dueDate")
    private LocalDate dueDate;

    @OneToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY,optional = true)
    private Payment payment;


}

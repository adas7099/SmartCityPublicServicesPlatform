package com.SmartCity.UtilityBilling.entity;

import com.SmartCity.UtilityBilling.model.enums.PaymentModeEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.Digits;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

//Payment: id, billId, paymentDate, paymentMode, transactionId
@Data
@Entity
@Table(name = "Payment")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Payment {
    @Id
    @Column(name = "paymentId")
    @GeneratedValue(strategy =  GenerationType.AUTO)
    private Long paymentId;

    @Column(name = "paymentDate")
    private LocalDate paymentDate;

    @Column(name = "paymentMode")
    @Enumerated(EnumType.STRING)
    private PaymentModeEnum paymentMode;

    @Column(name = "transactionId")
    private String transactionId;

    @OneToOne
    @JoinColumn(name = "billId")
    private Bill bill;
}

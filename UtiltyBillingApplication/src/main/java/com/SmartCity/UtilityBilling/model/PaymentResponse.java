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
public class PaymentResponse {
    private Long paymentId;
    private LocalDate paymentDate;
    private String paymentMode;
    private String transactionId;
    private BillResponse billResponse;
}

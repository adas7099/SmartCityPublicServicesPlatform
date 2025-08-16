package com.SmartCity.UtilityBilling.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentRequest {
    @Min(1)
    @NotNull
    private int paymentId;
    @NotBlank
    private String transactionId;
    @NotBlank
    private String paymentMode;
    @NotNull
    private int billId;

}

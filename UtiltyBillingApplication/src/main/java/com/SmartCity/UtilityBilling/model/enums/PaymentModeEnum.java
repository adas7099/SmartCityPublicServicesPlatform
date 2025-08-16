package com.SmartCity.UtilityBilling.model.enums;

import lombok.Getter;

@Getter
public enum PaymentModeEnum {
    CREDITCARD("CREDITCARD")
    ,DEBITCARD("DEBITCARD")
    ,UPI("UPI")
    ,PAYPAL("PAYPAL");

    private String value;

    PaymentModeEnum(String value){
        this.value=value;
    }
}

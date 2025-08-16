package com.SmartCity.UtilityBilling.model.enums;

import lombok.Getter;

@Getter
public enum BillStatusEnum {
    PAID("PAID"),UNPAID("UNPAID");

    private String value;

    BillStatusEnum(String value){
        this.value=value;
    }

}

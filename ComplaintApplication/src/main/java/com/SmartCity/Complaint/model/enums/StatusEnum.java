package com.SmartCity.Complaint.model.enums;

import lombok.Getter;

@Getter
public enum StatusEnum {
    OPEN("OPEN"),
    INPROGRESS("INPROGRESS"),
    RESOLVE("RESOLVE");
    private String value;

    StatusEnum(String value){
        this.value=value;
    }

}

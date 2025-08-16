package com.SmartCity.Department.model.enums;

import lombok.Getter;

@Getter
public enum DepartmentType {
    ELECTRICITY("ELECTRICITY"),
    WATER("WATER"),
    TRANSPORT("TRANSPORT");

    private String deptCode;

    DepartmentType(String deptCode){
        this.deptCode=deptCode;
    }
}

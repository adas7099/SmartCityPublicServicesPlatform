package com.SmartCity.UtilityBilling.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DepartmentResponse {
    private Long deptId;
    private String deptName;
    private String deptType;
    private Long headCitizenId;
    private String headName;
    private String contactEmail;
}

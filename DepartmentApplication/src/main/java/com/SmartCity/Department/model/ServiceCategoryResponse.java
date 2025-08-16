package com.SmartCity.Department.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ServiceCategoryResponse {
    private Long serviceCategoryId;
    private String serviceCategoryName;
    private DepartmentResponse departmentResponse;

}

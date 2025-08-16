package com.SmartCity.Department.transformer;

import com.SmartCity.Department.entity.ServiceCategory;
import com.SmartCity.Department.model.ServiceCategoryResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ServiceCategoryTransformer {

    @Autowired
    private DepartmentTransformer departmentTransformer;

    public ServiceCategoryResponse transform(ServiceCategory serviceCategory){
        return ServiceCategoryResponse.builder().serviceCategoryId(serviceCategory.getServiceCategoryId())
                .serviceCategoryName(serviceCategory.getServiceCategoryName())
                .departmentResponse(departmentTransformer.transform(serviceCategory.getDepartment()))
                .build();
    }
}

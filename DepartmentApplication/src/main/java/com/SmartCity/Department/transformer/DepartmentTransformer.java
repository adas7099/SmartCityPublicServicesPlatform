package com.SmartCity.Department.transformer;

import com.SmartCity.Department.entity.Department;
import com.SmartCity.Department.exception.DataValidationException;
import com.SmartCity.Department.model.DepartmentRequest;
import com.SmartCity.Department.model.DepartmentResponse;
import com.SmartCity.Department.model.ErrorData;
import com.SmartCity.Department.model.enums.DepartmentType;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DepartmentTransformer {
    public Department transform(DepartmentRequest departmentRequest, String headName) throws DataValidationException {
        return Department.builder()
                .deptName(departmentRequest.getDeptName())
                .deptType(getDeptType(departmentRequest.getDeptType()))
                .headCitizenId((long) departmentRequest.getHeadCitizenId())
                .headName(headName)
                .contactEmail(departmentRequest.getContactEmail())
                .build();
    }
    public DepartmentResponse transform(Department department){
        return DepartmentResponse.builder()
                .deptId(department.getDeptId())
                .deptName(department.getDeptName())
                .deptType(department.getDeptType().getDeptCode())
                .headCitizenId(department.getHeadCitizenId())
                .headName(department.getHeadName())
                .contactEmail(department.getContactEmail()).build();
    }
    private DepartmentType getDeptType(String deptType) throws DataValidationException {
        try{
            return DepartmentType.valueOf(deptType.toUpperCase());
        }
        catch (IllegalArgumentException ex){
            throw new DataValidationException(List.of(
                    ErrorData.builder().field("deptType").message("DeptType ->"+deptType+" is Not Valid, Valid values are :"+DepartmentType.values()).build())
                    ,"Error occurs while adding/updating Department");
        }
    }
}

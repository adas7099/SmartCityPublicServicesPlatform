package com.SmartCity.Department.validation;

import com.SmartCity.Department.entity.Department;
import com.SmartCity.Department.exception.DataValidationException;
import com.SmartCity.Department.model.DepartmentRequest;
import com.SmartCity.Department.model.ErrorData;
import com.SmartCity.Department.repository.DepartmentRepository;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.SmartCity.Department.utils.Constants.DEPTSIZE;

@Component
public class RequestValidation {
    @Autowired
    private DepartmentRepository departmentRepository;
    public void deptRequestValidationForRegisterFlow(DepartmentRequest departmentRequest) throws DataValidationException {
        List< ErrorData> errorDatas=new ArrayList<>();
        if(departmentRequest!=null){

            if(StringUtils.isNotBlank(departmentRequest.getDeptName())){
                Optional<Department> dept=departmentRepository.findByDeptName(departmentRequest.getDeptName());
                if(dept.isPresent()){
                    errorDatas.add(ErrorData.builder().field("deptName").message("DeptName Already Present").build());
                }

            }
        }
        if(!errorDatas.isEmpty()){
            throw new DataValidationException(errorDatas, "Department Register flow has some error");
        }
    }
    public void deptRequestValidationForUpdateFlow(DepartmentRequest departmentRequest,int id) throws DataValidationException {
        List<ErrorData> errorDatas = new ArrayList<>();
        if (departmentRequest != null) {

            Optional<Department> deptOptional=departmentRepository.findById((long) id);
            if (deptOptional.isEmpty()){
                errorDatas.add(ErrorData.builder().field("id").message("Department with id :"+id+" is not present for update").build());
            }
            else{
                Department department=deptOptional.get();
                if(!departmentRequest.getDeptName().equals(department.getDeptName())){
                    Optional<Department> departmentwithDeptName=departmentRepository.findByDeptName(departmentRequest.getDeptName());
                    if(departmentwithDeptName.isPresent()){
                        errorDatas.add(ErrorData.builder().field("deptName").message("DeptName Already Present").build());
                    }
                }
            }
        }
        if(!errorDatas.isEmpty()){
            throw new DataValidationException(errorDatas, "Department Update flow has some error");
        }

    }

    public void validateRegisterServiceCategory( int deptId) throws DataValidationException {
        List<ErrorData> errorDatas = new ArrayList<>();
        Optional<Department> deptOptional=departmentRepository.findById((long) deptId);
        if(deptOptional.isEmpty()){
            errorDatas.add(ErrorData.builder().field("deptId").message("Department is not present with id:"+deptId).build());
        }
        if(!errorDatas.isEmpty()){
            throw new DataValidationException(errorDatas, "ServiceCategory Register flow has some error");
        }
    }
}

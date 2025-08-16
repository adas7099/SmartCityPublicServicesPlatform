package com.SmartCity.Department.controller;

import com.SmartCity.Department.entity.Department;
import com.SmartCity.Department.entity.ServiceCategory;
import com.SmartCity.Department.exception.DataValidationException;
import com.SmartCity.Department.model.DepartmentRequest;
import com.SmartCity.Department.model.DepartmentResponse;
import com.SmartCity.Department.model.ServiceCategoryResponse;
import com.SmartCity.Department.service.DepartmentService;
import com.SmartCity.Department.service.ServiceCategoryService;
import com.SmartCity.Department.validation.RequestValidation;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DepartmentController {

    @Autowired
    private RequestValidation requestValidation;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private ServiceCategoryService serviceCategoryService;

    @PostMapping("/dept/register")
    public ResponseEntity<String> saveDept(@RequestBody DepartmentRequest departmentRequest) throws DataValidationException {
       requestValidation.deptRequestValidationForRegisterFlow(departmentRequest);
       Department department=departmentService.saveDepartment(departmentRequest);
       return ResponseEntity.ok("Department saved successfully with id:"+department.getDeptId());

    }
    @PutMapping("/dept/update/{id}")
    public ResponseEntity<String> updateDept(@PathVariable @Min(1) int id, @RequestBody DepartmentRequest departmentRequest) throws DataValidationException {
        requestValidation.deptRequestValidationForUpdateFlow(departmentRequest,id);
        Department department=departmentService.updateDepartment(id,departmentRequest);
        return ResponseEntity.ok("Department updated successfully ");

    }
    @DeleteMapping("/dept/delete/{id}")
    public ResponseEntity<String> deleteDept(@PathVariable @Min(1) int id) {
        departmentService.deleteDeptById(id);
        return ResponseEntity.ok("Department is deleted successfully with id:"+id);
    }
    @GetMapping("/dept/{id}")
    public ResponseEntity<DepartmentResponse> getDepartmentById(@PathVariable @Min(1) int id){
        DepartmentResponse departmentResponse = departmentService.getDeptById(id);
        return ResponseEntity.ok(departmentResponse);
    }

    @PostMapping("/serviceCategory/register")
    public ResponseEntity<String> registerServiceCategory(@RequestParam("name") @NotBlank String serviceCategoryName, @RequestParam("deptId") @Min(1) int deptId) throws DataValidationException {
        requestValidation.validateRegisterServiceCategory(deptId);
        serviceCategoryService.saveServiceCategory(serviceCategoryName,deptId);
        return ResponseEntity.ok("ServiceCategory is saved successfully");
    }
    @GetMapping("/serviceCategory/{id}")
    public ResponseEntity<ServiceCategoryResponse> getServiceCategoryById(@PathVariable  @Min(1) int id){
        ServiceCategoryResponse serviceCategoryResponse = serviceCategoryService.getById(id);
        return ResponseEntity.ok(serviceCategoryResponse);
    }
    @DeleteMapping("/serviceCategory/delete/{id}")
    public ResponseEntity<String> deleteServiceCategoryById(@PathVariable @Min(1) int id){
        serviceCategoryService.deleteById(id);
        return ResponseEntity.ok("ServiceCategory Deleted with id:"+id);
    }
    @GetMapping("/serviceCategory/fetchDepartment/{serviceCategoryId}")
    public ResponseEntity<DepartmentResponse> fetchDepartmentByserviceCategoryId(@PathVariable @Min(1) int serviceCategoryId){
        DepartmentResponse departmentResponse =serviceCategoryService.getById(serviceCategoryId).getDepartmentResponse();
        return ResponseEntity.ok(departmentResponse);
    }
    @GetMapping("/dept/fetchServiceCategory/{deptId}")
    public ResponseEntity<List<ServiceCategoryResponse>> fetchServiceCategoryCategoryByDeptId(@PathVariable @Min(1) int deptId){
        List<ServiceCategoryResponse> serviceCategoryResponseList=departmentService.getServiceCategoryByDeptId(deptId);
        return ResponseEntity.ok(serviceCategoryResponseList);
    }
}

package com.SmartCity.Department.service;

import com.SmartCity.Department.entity.Department;
import com.SmartCity.Department.entity.ServiceCategory;
import com.SmartCity.Department.exception.DataValidationException;
import com.SmartCity.Department.model.ErrorData;
import com.SmartCity.Department.model.ServiceCategoryResponse;
import com.SmartCity.Department.repository.DepartmentRepository;
import com.SmartCity.Department.repository.ServiceCategoryRepository;
import com.SmartCity.Department.transformer.ServiceCategoryTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ServiceCategoryService {

    @Autowired
    private ServiceCategoryRepository serviceCategoryRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private ServiceCategoryTransformer serviceCategoryTransformer;

    public ServiceCategory saveServiceCategory(String serviceCategoryName, int deptId) {
        Department department = departmentRepository.findById((long) deptId)
                .orElseThrow(() -> new NoSuchElementException("No Department found with Id:" + deptId));
        ServiceCategory serviceCategory = ServiceCategory.builder()
                .serviceCategoryName(serviceCategoryName)
                .department(department).build();
        serviceCategory = serviceCategoryRepository.save(serviceCategory);
        return serviceCategory;
    }


    public ServiceCategoryResponse getById(int id) {
        ServiceCategory serviceCategory = serviceCategoryRepository.findById((long) id)
                .orElseThrow(() -> new NoSuchElementException("No ServiceCategory Found with id:" + id));
        return serviceCategoryTransformer.transform(serviceCategory);
    }

    public void deleteById(int id) {
        ServiceCategory serviceCategory = serviceCategoryRepository.findById((long) id)
                .orElseThrow(() -> new NoSuchElementException("No ServiceCategory Found with id:" + id));
        serviceCategoryRepository.delete(serviceCategory);
    }
}
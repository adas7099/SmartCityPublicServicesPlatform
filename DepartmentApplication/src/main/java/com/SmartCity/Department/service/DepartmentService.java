package com.SmartCity.Department.service;

import com.SmartCity.Department.adaptor.CitizenAdaptor;
import com.SmartCity.Department.entity.Department;
import com.SmartCity.Department.entity.ServiceCategory;
import com.SmartCity.Department.exception.DataValidationException;
import com.SmartCity.Department.model.*;
import com.SmartCity.Department.repository.DepartmentRepository;
import com.SmartCity.Department.transformer.DepartmentTransformer;
import com.SmartCity.Department.transformer.ServiceCategoryTransformer;
import jakarta.validation.constraints.Min;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentTransformer departmentTransformer;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private CitizenAdaptor citizenAdaptor;

    @Autowired
    private ServiceCategoryTransformer serviceCategoryTransformer;

    public Department saveDepartment(DepartmentRequest departmentRequest) throws DataValidationException {
        CitizenResponse citizenResponse=citizenAdaptor.callForRetrieveCitizen(departmentRequest.getHeadCitizenId());
        if(citizenResponse==null){
            throw new DataValidationException(List.of(ErrorData.builder().field("headCitizenId").message("no Citizen is present with the id:"+departmentRequest.getHeadCitizenId()).build()),"DB validation failed");
        }
        String headName=getHeadCitizenName(citizenResponse);
        Department dept=departmentTransformer.transform(departmentRequest,headName);
        return departmentRepository.save(dept);
    }
    public Department updateDepartment(int id,DepartmentRequest departmentRequest) throws DataValidationException {
        Optional<Department> deptOptional=departmentRepository.findById((long) id);
        String headName="";
        if(deptOptional.isPresent()){
            Department department=deptOptional.get();
            if(department.getHeadCitizenId()!=departmentRequest.getHeadCitizenId()){
                CitizenResponse citizenResponse=citizenAdaptor.callForRetrieveCitizen(departmentRequest.getHeadCitizenId());
                if(citizenResponse==null){
                    throw new DataValidationException(List.of(ErrorData.builder().field("headCitizenId").message("no Citizen is present with the id:"+departmentRequest.getHeadCitizenId()).build()),"DB validation failed");
                }
                headName =getHeadCitizenName(citizenResponse);
            }
            else {
                headName=department.getHeadName();
            }
            Department updateDept=departmentTransformer.transform(departmentRequest,headName);
            updateDept.setDeptId((long)id);
            return departmentRepository.save(updateDept);
        }
        return null;

    }
    private String getHeadCitizenName(CitizenResponse headCitizen){
        if(headCitizen!=null){
            return headCitizen.getFirstName()+" "+
                    (StringUtils.isNotBlank(headCitizen.getMidName())?(headCitizen.getMidName()+" "):"")
                    +headCitizen.getLastName();
        }
        return "";
    }
    public void deleteDeptById(int id)  {
        Department department = departmentRepository.findById((long) id)
                .orElseThrow(()->new NoSuchElementException("No Department found with deptId:"+id));
        departmentRepository.delete(department);
    }

    public DepartmentResponse getDeptById( int deptId) {
        Department department = departmentRepository.findById((long) deptId)
                .orElseThrow(()->new NoSuchElementException("No Department found with deptId:"+deptId));
        return departmentTransformer.transform(department);

    }

    public List<ServiceCategoryResponse> getServiceCategoryByDeptId( int deptId) {
        Department department = departmentRepository.findById((long) deptId)
                .orElseThrow(()->new NoSuchElementException("No Department found with deptId:"+deptId));
        List<ServiceCategory> serviceCategories=department.getServiceCategoryList();
        List<ServiceCategoryResponse> serviceCategoryResponseList=serviceCategories.stream().map(serviceCategory -> serviceCategoryTransformer.transform(serviceCategory)).toList();
        return serviceCategoryResponseList;
    }
}

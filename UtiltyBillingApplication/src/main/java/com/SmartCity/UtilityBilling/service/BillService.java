package com.SmartCity.UtilityBilling.service;

import com.SmartCity.UtilityBilling.Repository.BillRepository;
import com.SmartCity.UtilityBilling.adaptor.CitizenAdaptor;
import com.SmartCity.UtilityBilling.adaptor.DepartmentAdaptor;
import com.SmartCity.UtilityBilling.adaptor.EmailAdaptor;
import com.SmartCity.UtilityBilling.entity.Bill;
import com.SmartCity.UtilityBilling.entity.Payment;
import com.SmartCity.UtilityBilling.exception.DataValidationException;
import com.SmartCity.UtilityBilling.model.*;
import com.SmartCity.UtilityBilling.transformer.BillTransformer;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private BillTransformer billTransformer;
    @Autowired
    private CitizenAdaptor citizenAdaptor;

    @Autowired
    private DepartmentAdaptor departmentAdaptor;

    @Autowired
    private EmailAdaptor emailAdaptor;

    public Long generateBill(BillRequest billRequest) throws DataValidationException {
        DepartmentResponse departmentResponse = getDeptResponse(billRequest.getDeptId());
        CitizenResponse  citizenResponse = getCitizenResponse(billRequest.getCitizenId());
        String citizenName=getCitizenName(citizenResponse);
        Bill bill =billTransformer.transform(billRequest,citizenName);
        bill=billRepository.save(bill);
        BillResponse billResponse=billTransformer.transform(bill,departmentResponse,citizenResponse);
        emailAdaptor.sendBillToUser(billResponse);
        return bill.getBillId();
    }



    public void updateBill(int billId, BillRequest billRequest) throws DataValidationException {
        Bill bill =billRepository.findById((long) billId)
                .orElseThrow(()-> new NoSuchElementException("No bill found with id:"+billId));
        if(bill.getDeptId()==null||!Objects.equals(bill.getDeptId(),(long) billRequest.getDeptId())){
            getDeptResponse(billRequest.getDeptId());
        }
        String citizenName;
        if(bill.getCitizenId()==null||!Objects.equals(bill.getCitizenId(),(long) billRequest.getCitizenId())){
            CitizenResponse citizenResponse=getCitizenResponse(billRequest.getCitizenId());
            citizenName=getCitizenName(citizenResponse);
        }
        else {
            citizenName=bill.getCitizenName();
        }
        Bill billToUpdate =billTransformer.transform(billRequest,citizenName);
        billRepository.save(billToUpdate);

    }
    public List<BillResponse> fetchBillsByCitizenId(int citizenId){
        List<Bill> bills=billRepository.findByCitizenId(citizenId);
        CitizenResponse citizenResponse=citizenAdaptor.callForRetrieveCitizen(citizenId);
        return bills.stream().map(bill -> {
            DepartmentResponse departmentResponse=departmentAdaptor.getDept(Math.toIntExact(bill.getDeptId()));
            return  billTransformer.transform(bill,departmentResponse,citizenResponse);
        }).toList();
    }
    public void deleteBillById(int billId){
        Bill bill =billRepository.findById((long) billId)
                .orElseThrow(()-> new NoSuchElementException("No bill found with id:"+billId));
        billRepository.delete(bill);
    }
    public BillResponse getBillById(int billId) throws DataValidationException {

        Bill bill =billRepository.findById((long) billId)
                .orElseThrow(()-> new NoSuchElementException("No bill found with id:"+billId));
        DepartmentResponse departmentResponse = getDeptResponse(Math.toIntExact(bill.getDeptId()));
        CitizenResponse  citizenResponse = getCitizenResponse(Math.toIntExact(bill.getCitizenId()));
        BillResponse billResponse=billTransformer.transform(bill,departmentResponse,citizenResponse);
        return billResponse;
    }
    private CitizenResponse getCitizenResponse(int citizenId) throws DataValidationException {
        CitizenResponse citizenResponse=citizenAdaptor.callForRetrieveCitizen(citizenId);
        if(citizenResponse==null){
            throw new DataValidationException(List.of(ErrorData.builder().field("citizenId").message("No citizen found with  id:"+citizenId).build()),"Error while generating/updating bill");
        }
        return citizenResponse;

    }
    private DepartmentResponse getDeptResponse(int deptId) throws DataValidationException {
        DepartmentResponse departmentResponse= departmentAdaptor.getDept(deptId);
        if(departmentResponse==null){
            throw new DataValidationException(List.of(ErrorData.builder().field("deptId").message("Department is not present with id"+deptId).build()),"Error while adding/update complaint");
        }
        return departmentResponse;
    }
    private String getCitizenName(CitizenResponse CitizenResponse){
        if(CitizenResponse!=null){
            return CitizenResponse.getFirstName()+" "+
                    (StringUtils.isNotBlank(CitizenResponse.getMidName())?(CitizenResponse.getMidName()+" "):"")
                    +CitizenResponse.getLastName();
        }
        return "";
    }
}

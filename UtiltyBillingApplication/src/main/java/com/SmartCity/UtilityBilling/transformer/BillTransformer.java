package com.SmartCity.UtilityBilling.transformer;

import com.SmartCity.UtilityBilling.entity.Bill;
import com.SmartCity.UtilityBilling.exception.DataValidationException;
import com.SmartCity.UtilityBilling.model.*;
import com.SmartCity.UtilityBilling.model.enums.BillStatusEnum;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@Component
public class BillTransformer {

    public Bill transform(BillRequest billRequest, String citizenName) throws DataValidationException {
        if(billRequest ==null)
            return null;
        return Bill.builder()
                .deptId((long) billRequest.getDeptId())
                .citizenId((long) billRequest.getCitizenId())
                .citizenName(citizenName)
                .consumerNo(billRequest.getConsumerNo())
                .month(billRequest.getMonth())
                .amount(billRequest.getAmount())
                .dueDate(LocalDate.now())
                .status(getValidBillStatus(billRequest.getStatus())).build();
    }
    private BillStatusEnum getValidBillStatus(String status) throws DataValidationException {
        try {
            return BillStatusEnum.valueOf(status);
        }
        catch (IllegalArgumentException ex){
            throw new DataValidationException(
                    List.of(ErrorData.builder().field("status").message("Status is Invalid").build())
                    ,"Error occurs while registering or updating bill"
            );
        }
    }




    public BillResponse transform(Bill bill, DepartmentResponse departmentResponse, CitizenResponse citizenResponse) {
        if(bill == null)
            return null;
        return BillResponse.builder()
                .billId(bill.getBillId())
                .deptId(bill.getDeptId())
                .deptType(departmentResponse!=null?departmentResponse.getDeptType():"")
                .deptName(departmentResponse!=null?departmentResponse.getDeptName():"")
                //todo need to finish
                .citizenName(bill.getCitizenName())
                .fullAddress(citizenResponse!=null?getFullAddress(citizenResponse.getAddressResponse()):"")
                .citizenId(bill.getCitizenId())
                .citizenEmailId(citizenResponse!=null? citizenResponse.getEmailId() : "")
                .consumerNo(bill.getConsumerNo())
                .amount(String.format("%.2f",bill.getAmount()))
                .status(bill.getStatus().getValue())
                .dueDate(bill.getDueDate())
                .month(Month.of(bill.getMonth()).name())
                .build();
    }
    private String getFullAddress(AddressResponse addressResponse) {
        if(addressResponse==null)
            return "";
        return addressResponse.getAddressId()+","+addressResponse.getStreet()+" "+
                addressResponse.getCity()+" = "+addressResponse.getPincode();
    }
}


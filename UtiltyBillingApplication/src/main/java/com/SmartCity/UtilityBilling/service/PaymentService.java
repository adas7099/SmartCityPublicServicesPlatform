package com.SmartCity.UtilityBilling.service;

import com.SmartCity.UtilityBilling.Repository.BillRepository;
import com.SmartCity.UtilityBilling.Repository.PaymentRepository;
import com.SmartCity.UtilityBilling.adaptor.CitizenAdaptor;
import com.SmartCity.UtilityBilling.adaptor.DepartmentAdaptor;
import com.SmartCity.UtilityBilling.entity.Bill;
import com.SmartCity.UtilityBilling.entity.Payment;
import com.SmartCity.UtilityBilling.exception.DataValidationException;
import com.SmartCity.UtilityBilling.model.*;
import com.SmartCity.UtilityBilling.model.enums.BillStatusEnum;
import com.SmartCity.UtilityBilling.transformer.BillTransformer;
import com.SmartCity.UtilityBilling.transformer.PaymentTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private PaymentTransformer paymentTransformer;

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private BillTransformer billTransformer;

    @Autowired
    private CitizenAdaptor citizenAdaptor;

    @Autowired
    private DepartmentAdaptor departmentAdaptor;


    public Long recordPayment(PaymentRequest paymentRequest) throws DataValidationException {
        Bill bill =billRepository.findById((long) paymentRequest.getBillId())
                .orElseThrow(()-> new NoSuchElementException("No bill found with id:"+paymentRequest.getBillId()));
        if(bill.getStatus().equals(BillStatusEnum.PAID)){
            throw new DataValidationException(
                    List.of(ErrorData.builder().field("billId").message("Bill is already paid").build())
                    ,"Error while recording Payment"
            );
        }
        Payment payment=paymentTransformer.transform(paymentRequest,bill);
        payment = paymentRepository.save(payment);
        return payment.getPaymentId();

    }
    public List<PaymentResponse> fetchPaymentByCitizenId(int citizenId) throws DataValidationException {
        List<Bill> bills=billRepository.findByCitizenId(citizenId);
        CitizenResponse citizenResponse=getCitizenResponse(citizenId);
        return bills.stream().map(bill -> {
            Payment payment=paymentRepository.findByBillBillId(bill.getBillId());
            PaymentResponse paymentResponse=paymentTransformer.transform(payment);
            DepartmentResponse departmentResponse=departmentAdaptor.getDept(Math.toIntExact(bill.getDeptId()));
            paymentResponse.setBillResponse(billTransformer.transform(bill,departmentResponse,citizenResponse));
            return paymentResponse;
        }).toList();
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

}

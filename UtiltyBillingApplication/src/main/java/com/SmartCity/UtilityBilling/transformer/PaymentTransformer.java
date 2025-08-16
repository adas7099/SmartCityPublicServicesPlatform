package com.SmartCity.UtilityBilling.transformer;

import com.SmartCity.UtilityBilling.Repository.BillRepository;
import com.SmartCity.UtilityBilling.entity.Bill;
import com.SmartCity.UtilityBilling.entity.Payment;
import com.SmartCity.UtilityBilling.exception.DataValidationException;
import com.SmartCity.UtilityBilling.model.ErrorData;
import com.SmartCity.UtilityBilling.model.PaymentRequest;
import com.SmartCity.UtilityBilling.model.PaymentResponse;
import com.SmartCity.UtilityBilling.model.enums.PaymentModeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@Component
public class PaymentTransformer {


    public Payment transform(PaymentRequest paymentRequest,Bill bill) throws DataValidationException {
        if(paymentRequest ==null)
            return null;
       return Payment.builder()
                .paymentMode(getValidPaymentMode(paymentRequest.getPaymentMode()))
                .paymentDate(LocalDate.now())
                .transactionId(paymentRequest.getTransactionId())
                .bill(bill).build();
    }
    private PaymentModeEnum getValidPaymentMode(String paymentMode) throws DataValidationException {
        try{
            return PaymentModeEnum.valueOf(paymentMode);
        }
        catch (IllegalArgumentException ex){
            throw new DataValidationException(
                    List.of(ErrorData.builder().field("paymentMode").message("paymentMode is not valid").build())
                    ,"Error while recording Payment"
            );
        }
    }
    public PaymentResponse transform(Payment payment){
        if(payment==null)
            return null;
        return PaymentResponse.builder()
                .paymentId(payment.getPaymentId())
                .paymentDate(payment.getPaymentDate())
                .paymentMode(payment.getPaymentMode().getValue())
                .transactionId(payment.getTransactionId()).build();
    }
}

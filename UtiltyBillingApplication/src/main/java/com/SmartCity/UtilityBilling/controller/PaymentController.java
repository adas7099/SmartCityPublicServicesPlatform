package com.SmartCity.UtilityBilling.controller;

import com.SmartCity.UtilityBilling.exception.DataValidationException;
import com.SmartCity.UtilityBilling.model.PaymentRequest;
import com.SmartCity.UtilityBilling.model.PaymentResponse;
import com.SmartCity.UtilityBilling.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/payment/record")
    public ResponseEntity<String> recordPayment(@RequestBody PaymentRequest paymentRequest) throws DataValidationException {
        long paymentId=paymentService.recordPayment(paymentRequest);
        return ResponseEntity.ok("Payment is Recorded with id:"+paymentId);
    }
    @GetMapping("/payment/citizen/{id}")
    public ResponseEntity<List<PaymentResponse>> fetchPaymentRecordByCitizenId(@PathVariable("id") int citizenId) throws DataValidationException {
        List<PaymentResponse> paymentResponses=paymentService.fetchPaymentByCitizenId(citizenId);
        return ResponseEntity.ok(paymentResponses);
    }
}

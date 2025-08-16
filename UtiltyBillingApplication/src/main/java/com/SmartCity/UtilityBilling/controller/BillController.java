package com.SmartCity.UtilityBilling.controller;

import com.SmartCity.UtilityBilling.exception.DataValidationException;
import com.SmartCity.UtilityBilling.model.BillRequest;
import com.SmartCity.UtilityBilling.model.BillResponse;
import com.SmartCity.UtilityBilling.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BillController {

    @Autowired
    private BillService billService;

    @PostMapping("/bill/generate")
    public ResponseEntity<String> generateBill(@RequestBody BillRequest billRequest) throws DataValidationException {
        long billId= billService.generateBill(billRequest);
        return ResponseEntity.ok("Bill is generated with Id:"+billId);
    }
    @PutMapping("/bill/update/{id}")
    public ResponseEntity<String> updateBIll(@PathVariable("id") int billId,@RequestBody BillRequest billRequest) throws DataValidationException {
        billService.updateBill(billId,billRequest);
        return ResponseEntity.ok("Bill is updated successfully");
    }
    @GetMapping("/bill/citizen/{id}")
    public ResponseEntity<List<BillResponse>> getBillByCitizenId(@PathVariable("id") int citizenId){
        List<BillResponse> billResponses=billService.fetchBillsByCitizenId(citizenId);
        return ResponseEntity.ok(billResponses);
    }
    @GetMapping("/bill/{id}")
    public ResponseEntity<BillResponse> getBillById(@PathVariable int id) throws DataValidationException {
        BillResponse billResponse=billService.getBillById(id);
        return ResponseEntity.ok(billResponse);
    }
}

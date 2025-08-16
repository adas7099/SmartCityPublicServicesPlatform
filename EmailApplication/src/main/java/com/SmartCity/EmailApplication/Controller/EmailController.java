package com.SmartCity.EmailApplication.Controller;

import com.SmartCity.EmailApplication.model.BillResponse;
import com.SmartCity.EmailApplication.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Map;
import java.util.HashMap;

@RestController
public class EmailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/email/test")
    public void test(){
        String to= "adas7099@gmail.com";
        String subj="test";
        String body="hi";
        emailService.sendEmail(to,subj,body);
    }
    @PostMapping("/email/billGenerate")
    public void sendBill(@RequestBody BillResponse billResponse) throws IOException {
        emailService.SendBillToUser(billResponse);
    }
}

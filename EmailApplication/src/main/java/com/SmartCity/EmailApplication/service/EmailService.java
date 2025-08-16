package com.SmartCity.EmailApplication.service;

import com.SmartCity.EmailApplication.model.BillResponse;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.log4j.Log4j;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.text.StringSubstitutor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    public void SendBillToUser(BillResponse billResponse) throws IOException {
        File file = ResourceUtils.getFile("src/main/resources/mailTemplates/billgenerate.html");
        String content = new String(Files.readAllBytes(file.toPath()));
        Map<String, String> valuesMap = new HashMap<>();
        valuesMap.put("deptName",billResponse.getDeptName());
        valuesMap.put("name", billResponse.getCitizenName());
        valuesMap.put("fullAddress", billResponse.getFullAddress());
        valuesMap.put("deptType",billResponse.getDeptType());
        valuesMap.put("consumerNo",billResponse.getConsumerNo());
        valuesMap.put("amount",billResponse.getAmount());
        valuesMap.put("month",billResponse.getMonth());
        valuesMap.put("dueDate", String.valueOf(billResponse.getDueDate()));
        StringSubstitutor sub = new StringSubstitutor(valuesMap);
        String body=sub.replace(content);
        String to=billResponse.getCitizenEmailId();
        String subj=billResponse.getDeptType()+" Bill generated";
        sendEmail(to,subj,body);
    }
    public void sendEmail(String to ,String subject,String body){
        try {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "utf-8");
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body,true);
            log.info("to :"+ to);
            log.info("subject:"+subject);
            log.info("body:"+body);

            javaMailSender.send(mimeMessage);
        }
        catch (Exception e){
            log.info(e.getMessage());
        }
    }

}

package com.SmartCity.UtilityBilling.adaptor;

import com.SmartCity.UtilityBilling.exception.RestException;
import com.SmartCity.UtilityBilling.model.BillResponse;
import com.SmartCity.UtilityBilling.model.DepartmentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class EmailAdaptor {
    @Value("${smartcity.emailService.url}")
    private String emailServiceBaseUrl;

    @Autowired
    private RestClient restClient;

    public void sendBillToUser(BillResponse billResponse){
        String url =emailServiceBaseUrl+"/email/billGenerate";
        restClient.post()
                .uri(url)
                .body(billResponse)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
                    // Log the error details from the response body
                    throw new RestException(response.getStatusCode().value(), url, "Error while fetching department data");
                })
                .toBodilessEntity();
    }
}

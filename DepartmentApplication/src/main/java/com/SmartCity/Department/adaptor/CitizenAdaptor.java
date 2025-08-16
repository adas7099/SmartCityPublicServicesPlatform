package com.SmartCity.Department.adaptor;

import com.SmartCity.Department.exception.RestException;
import com.SmartCity.Department.model.CitizenResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CitizenAdaptor {
    @Value("${smartcity.citizen.url}")
    private String citizenBaseUrl;

    @Autowired
    private RestClient restClient;

    public CitizenResponse callForRetrieveCitizen(int citizenId){
        String url=citizenBaseUrl+"/citizen/"+citizenId;
        return restClient.get()
                .uri(url)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
                    // Log the error details from the response body
                    throw new RestException(response.getStatusCode().value(), url, "Error while fetching citizen date");
                })
                .body(CitizenResponse.class);
    }
}

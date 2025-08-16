package com.SmartCity.Complaint.adaptor;

import com.SmartCity.Complaint.exception.RestException;
import com.SmartCity.Complaint.model.CitizenResponse;
import com.SmartCity.Complaint.model.DepartmentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class DepartmentAdaptor {

    @Value("${smartcity.department.url}")
    private String departmentBaseUrl;

    @Autowired
    private RestClient restClient;

    public DepartmentResponse getDept(int deptId){
        String url=departmentBaseUrl+"/dept/"+deptId;
        return restClient.get()
                .uri(url)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
                    // Log the error details from the response body
                    throw new RestException(response.getStatusCode().value(), url, "Error while fetching department date");
                })
                .body(DepartmentResponse.class);
    }
}

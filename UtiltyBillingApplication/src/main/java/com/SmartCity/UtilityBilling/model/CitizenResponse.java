package com.SmartCity.UtilityBilling.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CitizenResponse {
    private Long citizenId;
    private String firstName;

    private String midName;

    private String lastName;


    private String mobile;
    private String emailId;
    private String aadharNo;


    private Integer age;

    private AddressResponse addressResponse;
}

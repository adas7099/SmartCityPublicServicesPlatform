package com.SmartCity.Citizen.Transformer;

import com.SmartCity.Citizen.entity.Citizen;
import com.SmartCity.Citizen.model.CitizenRequest;
import com.SmartCity.Citizen.model.CitizenResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.Instant;

@Component
public class CitizenTransformer {

    @Autowired
    AddressTransformer addressTransformer;

    public Citizen transform(CitizenRequest citizenRequest){
        return Citizen.builder()
                .firstName(citizenRequest.getFirstName())
                .midName(citizenRequest.getMidName())
                .lastName(citizenRequest.getLastName())
                .mobile(citizenRequest.getMobile())
                .emailId(citizenRequest.getEmailId())
                .aadharNo(citizenRequest.getAadharNo())
                .age(citizenRequest.getAge())
                .address(addressTransformer.transform(citizenRequest.getAddressRequest()))
                .createdAt(Timestamp.from(Instant.now())).build();
    }
    public CitizenResponse transform(Citizen citizen){
        return CitizenResponse.builder()
                .citizenId(citizen.getId())
                .firstName(citizen.getFirstName())
                .midName(citizen.getMidName())
                .lastName(citizen.getLastName())
                .mobile(citizen.getMobile())
                .emailId(citizen.getEmailId())
                .age(citizen.getAge())
                .addressResponse(addressTransformer.transform(citizen.getAddress())).build();
    }
}

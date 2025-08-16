package com.SmartCity.Citizen.Transformer;

import com.SmartCity.Citizen.entity.Address;
import com.SmartCity.Citizen.model.AddressRequest;
import com.SmartCity.Citizen.model.AddressResponse;
import org.springframework.stereotype.Component;

@Component
public class AddressTransformer {

    public Address transform(AddressRequest addressRequest){
        return Address.builder().city(addressRequest.getCity())
                .pincode(addressRequest.getPincode())
                .street(addressRequest.getStreet()).build();
    }
    public AddressResponse transform(Address address){
        if(address==null) return null;
        return AddressResponse.builder()
                .addressId(address.getAddressId())
                .city(address.getCity())
                .street(address.getStreet())
                .pincode(address.getPincode()).build();
    }
}

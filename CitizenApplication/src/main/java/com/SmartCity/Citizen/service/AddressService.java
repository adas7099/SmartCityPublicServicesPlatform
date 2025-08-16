package com.SmartCity.Citizen.service;

import com.SmartCity.Citizen.Exception.NoDataFoundException;
import com.SmartCity.Citizen.Transformer.AddressTransformer;
import com.SmartCity.Citizen.entity.Address;
import com.SmartCity.Citizen.model.AddressRequest;
import com.SmartCity.Citizen.repositories.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddressService {

    @Autowired
    private AddressTransformer addressTransformer;

    @Autowired
    private AddressRepository addressRepository;

    public void save(AddressRequest addressRequest,Long id){
        Address address =addressTransformer.transform(addressRequest);
        if(id!=null && id!=0) address.setAddressId(id);
        addressRepository.save(address);
    }
    public Address findById(Long id){

        return addressRepository.findById(id).orElseThrow(()->new NoDataFoundException("no Address found at id:"+id));
    }
    public void deleteById(Long id){
        Address address= findById(id);
        addressRepository.delete(address);
    }


}

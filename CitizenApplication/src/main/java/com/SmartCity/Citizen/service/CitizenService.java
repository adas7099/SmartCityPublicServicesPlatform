package com.SmartCity.Citizen.service;

import com.SmartCity.Citizen.Exception.DataValidationException;
import com.SmartCity.Citizen.Transformer.AddressTransformer;
import com.SmartCity.Citizen.Transformer.CitizenTransformer;
import com.SmartCity.Citizen.entity.Address;
import com.SmartCity.Citizen.entity.Citizen;
import com.SmartCity.Citizen.model.CitizenRequest;
import com.SmartCity.Citizen.model.CitizenResponse;
import com.SmartCity.Citizen.model.ErrorData;
import com.SmartCity.Citizen.repositories.AddressRepository;
import com.SmartCity.Citizen.repositories.CitizenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class CitizenService {
    @Autowired
    private CitizenRepository citizenRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private CitizenTransformer citizenTransformer;

    @Autowired
    private AddressTransformer addressTransformer;

    public void save(CitizenRequest citizenRequest){
        Citizen citizen=citizenTransformer.transform(citizenRequest);
        Address address =citizen.getAddress();
        address.setCitizen(citizen);
        address=addressRepository.save(address);
        citizen=citizenRepository.save(citizen);


    }
    public Citizen findById(Long id){
        return citizenRepository.findById(id).orElseThrow(()->new NoSuchElementException("citizen is not found for id :"+id));
    }
    public void deleteById(long id) throws DataValidationException {
        Citizen citizen =findById(id);
        citizenRepository.delete(citizen);

    }
    public CitizenResponse transformCitizen(Citizen citizen){
        return citizenTransformer.transform(citizen);
    }
}

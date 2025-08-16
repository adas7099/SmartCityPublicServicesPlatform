package com.SmartCity.Citizen.service;

import com.SmartCity.Citizen.Exception.FilterException;
import com.SmartCity.Citizen.entity.Address;
import com.SmartCity.Citizen.entity.Citizen;
import com.SmartCity.Citizen.model.SearchRequest;
import com.SmartCity.Citizen.repositories.AddressRepository;
import com.SmartCity.Citizen.repositories.CitizenRepository;
import com.SmartCity.Citizen.repositories.Impl.AddressSpecification;
import com.SmartCity.Citizen.repositories.Impl.CitizenSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static com.SmartCity.Citizen.validation.SearchFields.*;

@Service
public class SearchService {
    @Autowired
    private CitizenRepository citizenRepository;

    @Autowired
    private AddressRepository addressRepository;
    public List<Citizen> filterCitizen(SearchRequest searchRequest) throws FilterException{

        AtomicReference<Specification<Citizen>> spec = new AtomicReference<>(null);

        Sort sort=null;
        searchRequest.getFilters().forEach(searchFilter -> {
            if(ValidCitizenSearchField.contains(searchFilter.getFilterBy())){
                Specification<Citizen> spec1 = CitizenSpecification.defineFilter(searchFilter.getFilterBy(),searchFilter.getFilterValue());
                if(spec.get()==null)
                    spec.set(spec1);
                else
                    spec.get().and(spec1);
            } else if (ValidAddressSearchField.contains(searchFilter.getFilterBy())) {
                Specification<Address> addressSpec= AddressSpecification.defineFilter(searchFilter.getFilterBy(),searchFilter.getFilterValue());
                List<Address> addresses =addressRepository.findAll(addressSpec);
                if(!CollectionUtils.isEmpty(addresses)){
                    Specification<Citizen> spec2=CitizenSpecification.defineFilterForAddress(addresses);
                    if(spec.get()==null)
                        spec.set(spec2);
                    else
                        spec.get().and(spec2);
                }

            }

        });
        if(ValidCitizenSortField.contains(searchRequest.getSortBy())){

            sort = CitizenSpecification.defineSort(searchRequest.getSortBy(),searchRequest.isSortAsc());
        }
        if(sort!=null)
            return citizenRepository.findAll(spec.get(),sort);
        else
            return citizenRepository.findAll(spec.get());

    }
}

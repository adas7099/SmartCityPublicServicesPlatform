package com.SmartCity.Citizen.repositories.Impl;

import com.SmartCity.Citizen.entity.Address;
import com.SmartCity.Citizen.entity.Citizen;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

import static com.SmartCity.Citizen.validation.SearchFields.*;
import static com.SmartCity.Citizen.validation.SearchFields.ID;

public class AddressSpecification {
    public static Specification<Address> defineFilter(String fieldName, String fieldValue) {
        if(List.of(STREET,CITY,PINCODE).contains(fieldName))
            return (root, query, builder) ->
                    fieldName == null ? builder.conjunction() : builder.equal(root.get(fieldName), fieldValue);
        else if(ADDRESSID.equals(fieldName)){
            try {
                Long id=Long.parseLong(fieldValue);
                return (root, query, builder) ->
                        fieldName == null ? builder.conjunction() : builder.equal(root.get(fieldName), id );
            } catch (NumberFormatException e) {
                throw new RuntimeException(e);
            }
        }

        return null;
    }
}

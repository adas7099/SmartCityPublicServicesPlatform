package com.SmartCity.Citizen.repositories.Impl;

import com.SmartCity.Citizen.entity.Address;
import com.SmartCity.Citizen.entity.Citizen;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.List;

import static com.SmartCity.Citizen.validation.SearchFields.*;

public class CitizenSpecification {
    public static Specification<Citizen> defineFilter(String fieldName, String fieldValue) {
        if(List.of(FIRSTNAME,MIDNAME,LASTNAME,MOBILE,ADDHARNO).contains(fieldName))
            return (root, query, builder) ->
                fieldName == null ? builder.conjunction() : builder.equal(root.get(fieldName), fieldValue);
        else if(ID.equals(fieldName)){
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
    public static Specification<Citizen> defineFilterForAddress(List<Address> addresses) {
        return new Specification<Citizen>() {

            @Override
            public Predicate toPredicate(Root<Citizen> root,
                                         CriteriaQuery<?> criteria, CriteriaBuilder cb) {
                return cb.in(root.get("address").in(addresses));
            }
        };
    }

    public static Sort defineSort(String sortBy, boolean sortAsc){
        if(sortAsc)
            return Sort.by(sortBy).ascending();
        else
            return Sort.by(sortBy).descending();
    }
}

package com.SmartCity.Citizen.validation;

import java.util.List;

public class SearchFields {

   public static final String ID="id";
   public static final String FIRSTNAME="firstName";
   public static final String MIDNAME="midName";
   public static final String LASTNAME="lastName";
    public static final String MOBILE="mobile";
    public static final String EMAILID="emailId";
    public static final String ADDHARNO= "aadharNo";
    public static final String ADDRESSID= "addressId";
    public static final String STREET="street";
    public static final String CITY="city";
    public static final String PINCODE="pincode";
    public static final String CREATEDAT="createdAt";
    public static final String AGE="age";

    public static final List<String> ValidCitizenSearchField=List.of(ID,FIRSTNAME,MIDNAME,LASTNAME,MOBILE,ADDHARNO,EMAILID);
    public static final List<String> ValidAddressSearchField=List.of(ADDRESSID,STREET,CITY,PINCODE);
    public static final List<String> ValidCitizenSortField=List.of(ID,FIRSTNAME,MIDNAME,LASTNAME,MOBILE,ADDHARNO,CREATEDAT,AGE,EMAILID);

}

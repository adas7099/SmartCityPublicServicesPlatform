package com.SmartCity.Citizen.Exception;

import lombok.Data;

@Data
public class FilterException extends Exception{
    private String fieldName;
    public FilterException(String fieldName,String message){
        super(message);
        this.fieldName=fieldName;
    }
}

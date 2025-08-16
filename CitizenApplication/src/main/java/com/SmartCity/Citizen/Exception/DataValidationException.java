package com.SmartCity.Citizen.Exception;

import com.SmartCity.Citizen.model.ErrorData;
import lombok.Data;

import java.util.List;

@Data
public class DataValidationException extends Exception{
    private List<ErrorData> errors;

    public DataValidationException(List<ErrorData> errors, String message){
        super(message);
        this.errors=errors;
    }
}

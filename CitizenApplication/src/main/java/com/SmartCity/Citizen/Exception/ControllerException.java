package com.SmartCity.Citizen.Exception;

import com.SmartCity.Citizen.model.ErrorData;
import com.SmartCity.Citizen.model.ErrorDetails;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.NoSuchElementException;

@ControllerAdvice
public class ControllerException {

    @ExceptionHandler(FilterException.class)
    public ResponseEntity<ErrorData> handleFilterException(FilterException ex){
        return ResponseEntity.badRequest()
                .body(ErrorData.builder().field(ex.getFieldName()).message(ex.getMessage()).build());
    }
    @ExceptionHandler(DataValidationException.class)
    public ResponseEntity<ErrorDetails> handleFilterException(DataValidationException ex){
        return ResponseEntity.badRequest()
                .body(ErrorDetails.builder().message(ex.getMessage()).dataList(ex.getErrors()).build());
    }
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ErrorData> handleNoSuchElementException(NoSuchElementException ex){
        return ResponseEntity.internalServerError().body(ErrorData.builder().message(ex.getMessage()).build());
    }

}

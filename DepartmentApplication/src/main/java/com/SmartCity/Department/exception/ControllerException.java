package com.SmartCity.Department.exception;

import com.SmartCity.Department.model.ErrorData;
import com.SmartCity.Department.model.ErrorDetails;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.NoSuchElementException;

@ControllerAdvice
public class ControllerException {

    @ExceptionHandler(DataValidationException.class)
    private ResponseEntity<ErrorDetails> handleFilterException(DataValidationException ex){
        return ResponseEntity.badRequest()
                .body(ErrorDetails.builder().message(ex.getMessage()).dataList(ex.getErrors()).build());
    }
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ErrorData> handleNoSuchElementException(NoSuchElementException ex){
        return ResponseEntity.internalServerError().body(ErrorData.builder().message(ex.getMessage()).build());
    }
}

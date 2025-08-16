package com.SmartCity.UtilityBilling.exception;

import lombok.Data;

@Data
public class RestException extends RuntimeException {
    private int errorCode;
    private String url;

    public RestException(int code, String url, String message) {
      super(message);
      this.url=url;
      this.errorCode=code;


    }
}

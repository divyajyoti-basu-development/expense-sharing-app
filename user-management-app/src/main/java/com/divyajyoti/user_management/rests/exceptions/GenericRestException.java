package com.divyajyoti.user_management.rests.exceptions;

import lombok.Data;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;

@Data
public class GenericRestException extends RuntimeException {

    private HttpStatus httpStatus;

    private HttpHeaders httpHeaders;

    public GenericRestException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }

    public GenericRestException(String message, HttpStatus httpStatus, HttpHeaders httpHeaders){
        super(message);
        this.httpStatus = httpStatus;
        this.httpHeaders = httpHeaders;
    }

}

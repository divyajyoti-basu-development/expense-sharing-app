package com.divyajyoti.group_management.aops;

import com.divyajyoti.group_management.rests.exceptions.GenericRestException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
@Slf4j
public class RestExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(GenericRestException.class)
    public ResponseEntity<?> genericRestExceptionHandler(GenericRestException genericException, WebRequest request){
        log.info("EXECUTING genericRestExceptionHandler FOR ERR: {}", genericException.getMessage());
        Map<String, Object> respData = new HashMap<>();
        respData.put("message", genericException.getMessage());
        respData.put("timestamp", LocalDateTime.now());
        return new ResponseEntity<>(respData, genericException.getHttpStatus());
    }
}

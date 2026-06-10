package com.hrs.hotel.service.exceptions;

import com.hrs.hotel.service.Payload.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResouceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handlerResourceNotFoundException(ResouceNotFoundException ex)
    {
        Map map = new HashMap();
        map.put("message", ex.getMessage());
        map.put("success", false);
        map.put("status", HttpStatus.NOT_FOUND);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
    }

    /*@ExceptionHandler(ResouceNotFoundException.class)
    ResponseEntity<ApiResponse> handlerResourceNotFoundException(ResouceNotFoundException ex)
    {
        String msg = ex.getMessage();
        ApiResponse response =  ApiResponse.builder().message(msg)
                .success(true).status(HttpStatus.NOT_FOUND).build();

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }*/
}
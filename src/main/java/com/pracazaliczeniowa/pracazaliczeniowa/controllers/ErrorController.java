package com.pracazaliczeniowa.pracazaliczeniowa.controllers;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;

@ControllerAdvice
public class ErrorController {

    @ExceptionHandler
    public ResponseEntity<Map<String, String>> handleInvalidLogin(IllegalAccessError error){
        return new  ResponseEntity<>(Map.of("error", error.getMessage()),HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler
    public ResponseEntity<Map<String, String>> handleInvalidRegister(IllegalArgumentException error){
        return new  ResponseEntity<>(Map.of("error", error.getMessage()),HttpStatus.FORBIDDEN);
    }

}

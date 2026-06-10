package com.dyashin.Product.Management.System.exception;

import com.dyashin.Product.Management.System.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice

public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleResourceNotFound(ResourceNotFoundException e) {
        ApiResponse<Object> response = new ApiResponse<>(true, null, e.getMessage());
        return new ResponseEntity<ApiResponse<Object>>(response, HttpStatus.NOT_FOUND);
    }
}


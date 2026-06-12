package com.product.api.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleProductNotFound(ProductNotFoundException ex){
        ErrorResponse error=new ErrorResponse(
                ex.getMessage(),
                HttpStatus.NOT_FOUND.value()
        );
        return  new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

    //json not redable
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException ex){
        ErrorResponse error=new ErrorResponse(
                "Invalid JSON format. Please check your request body.",
                HttpStatus.BAD_REQUEST.value()
        );
        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    }

    //generic exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericExcep(Exception ex){
        ErrorResponse error=new ErrorResponse(
                "Something went Wrong!.",
                HttpStatus.INTERNAL_SERVER_ERROR.value()
        );
        return  new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<HashMap<String,String>> handleMethodArgumentNotValidExcep(MethodArgumentNotValidException ex){
        HashMap<String,String> map=new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error->{
            map.put(error.getField(),error.getDefaultMessage());
        });

        return new ResponseEntity<>(map,HttpStatus.BAD_REQUEST);
    }

}

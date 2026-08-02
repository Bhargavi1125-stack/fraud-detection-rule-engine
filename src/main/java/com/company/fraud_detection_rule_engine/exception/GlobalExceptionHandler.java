package com.company.fraud_detection_rule_engine.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(
            ResourceNotFoundException exception) {


        ErrorResponse response =
                new ErrorResponse(
                        LocalDateTime.now(),
                        404,
                        exception.getMessage()
                );


        return new ResponseEntity<>(
                response,
                HttpStatus.NOT_FOUND
        );
    }


    @ExceptionHandler(DuplicateTransactionException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateTransaction(
            DuplicateTransactionException exception) {


        ErrorResponse response =
                new ErrorResponse(
                        LocalDateTime.now(),
                        409,
                        exception.getMessage()
                );


        return new ResponseEntity<>(
                response,
                HttpStatus.CONFLICT
        );
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(
            Exception exception) {


        ErrorResponse response =
                new ErrorResponse(
                        LocalDateTime.now(),
                        500,
                        exception.getMessage()
                );


        return new ResponseEntity<>(
                response,
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}
package com.challenge.api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class InvalidEmployeeAdvice {

    /**
     * InvalidEmployeeException Handler
     * @param exception Exception
     * @return Exception message
     */
    @ExceptionHandler(InvalidEmployeeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    String invalidEmployeeHandler(InvalidEmployeeException exception) {
        return exception.getMessage();
    }
}

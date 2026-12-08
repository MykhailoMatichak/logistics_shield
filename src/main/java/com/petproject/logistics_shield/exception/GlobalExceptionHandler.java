package com.petproject.logistics_shield.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler{

    @ExceptionHandler(ItemNotFoundException.class)
    public ProblemDetail hadleItemNotFound(ItemNotFoundException ex){

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setTitle("Item not found");
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }
}

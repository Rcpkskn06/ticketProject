package com.example.ticketing_backend.controller;

import com.example.ticketing_backend.exception.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String,String>> EventNotFound(NotFoundException exception)
    {
        Map<String,String> error = new HashMap<>();
        error.put("error", exception.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String,String>> OrderNotFound(NotFoundException exception)
    {
        Map<String,String> error = new HashMap<>();
        error.put("error", exception.getMessage());
        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String,String>> SeatNotFound(NotFoundException exception)
    {
        Map<String,String> error = new HashMap<>();
        error.put("error", exception.getMessage());
        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String,String>> TicketNotFound(NotFoundException exception)
    {
        Map<String,String> error = new HashMap<>();
        error.put("error", exception.getMessage());
        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String,String>> VenueNotFound(NotFoundException exception)
    {
        Map<String,String> error = new HashMap<>();
        error.put("error", exception.getMessage());
        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }
}

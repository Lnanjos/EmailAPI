package com.teste.emailapi;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalValidationHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex) {
        var erros = ex.getBindingResult()
                      .getFieldErrors()
                      .stream()
                      .map(error -> error.getField() + ": " + error.getDefaultMessage())
                      .toList();
        return ResponseEntity.badRequest().body(erros);
    }
}


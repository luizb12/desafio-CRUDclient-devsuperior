package com.DesafioClient.demo.controllers.handlers;

import com.DesafioClient.demo.dto.CustomError;
import com.DesafioClient.demo.dto.ValidationError;
import com.DesafioClient.demo.services.excepitions.DatabaseException;
import com.DesafioClient.demo.services.excepitions.ResourceNotFoundExcepition;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(ResourceNotFoundExcepition.class)
    public ResponseEntity<CustomError> resourceNotFound(ResourceNotFoundExcepition e , HttpServletRequest request) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        CustomError err = new CustomError(Instant.now(), 404, "Recurso nao Encontrado", request.getRequestURI());
        return ResponseEntity.status(status).body(err);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomError> ethodArgumentNotValid(MethodArgumentNotValidException e , HttpServletRequest request) {
        HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY;
        ValidationError err = new ValidationError(Instant.now(),status.value(), "Dados Invalidos", request.getRequestURI());
        for(FieldError f : e.getBindingResult().getFieldErrors()){
            err.addError(f.getField(), f.getDefaultMessage());
        }
        return ResponseEntity.status(status).body(err);
    }
    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<CustomError> database(DatabaseException e , HttpServletRequest request) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        CustomError err = new CustomError(Instant.now(), status.value(), "id nao encontrado", request.getRequestURI());
        return ResponseEntity.status(status).body(err);
    }
}




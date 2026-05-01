package com.celimar.hexagonal.adapters.in.controller.exception.handler;


import com.celimar.hexagonal.adapters.in.controller.exception.dto.ErrorDto;
import com.celimar.hexagonal.application.core.exception.ObjectNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.kafka.common.errors.ApiException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler
    public ResponseEntity<ErrorDto> apiExceptionHandler(ApiException e, HttpServletRequest request) {
//        return new ResponseEntity<>(errorDto, HttpStatus.INTERNAL_SERVER_ERROR);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(newErrorDto(HttpStatus.INTERNAL_SERVER_ERROR, e, request));
    }

    @ExceptionHandler
    public ResponseEntity<ErrorDto> objectNotFoundExceptionHandler(ObjectNotFoundException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(newErrorDto(HttpStatus.NOT_FOUND, e, request));
    }

    private ErrorDto newErrorDto(HttpStatus status, Exception e, HttpServletRequest request) {
        return new ErrorDto(System.currentTimeMillis(), status.value(), e.getMessage(), request.getRequestURI());
    }

}

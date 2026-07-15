package com.example.InventoryManagement.exception.handler;

import com.example.InventoryManagement.core.dto.ApiResponse;
import com.example.InventoryManagement.exception.DuplicateException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Objects;

@RestControllerAdvice
public class GlobalExceptionHandler { @ExceptionHandler(DuplicateException.class)
public ResponseEntity<ApiResponse> handleDuplicateException(DuplicateException e){
    ApiResponse apiResponse = new ApiResponse(false,e.getMessage(), HttpStatus.CONFLICT.value(), LocalDateTime.now());
    return new ResponseEntity<>(apiResponse, HttpStatus.CONFLICT);
}
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> handleValidationErrors(MethodArgumentNotValidException ex) {
        String error = Objects.requireNonNull(ex.getBindingResult().getFieldError()).getDefaultMessage();
        return new ResponseEntity<>(new ApiResponse(false, error, HttpStatus.BAD_REQUEST.value(),LocalDateTime.now()), HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleException(Exception ex) {
        ApiResponse apiResponse = new ApiResponse(false, "Something went wrong "+ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(), LocalDateTime.now());

        return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler(InvalidTokenException.class)
    public ResponseEntity<ApiResponse> handleInvalidException(InvalidTokenException e)
    {
        ApiResponse<?> apiResponse= new ApiResponse<>(false, "Something went wrong "+e.getMessage(),
                HttpStatus.UNAUTHORIZED.value(), LocalDateTime.now());
        return new ResponseEntity<>(apiResponse, HttpStatus.UNAUTHORIZED);
    }
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleNotFoundException(NotFoundException e)
    {
        ApiResponse<?> apiResponse= new ApiResponse<>(false, "Something went wrong "+e.getMessage(),
                HttpStatus.BAD_REQUEST.value(), LocalDateTime.now());
        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }


}

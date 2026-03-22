package com.leanquiz.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.leanquiz.common.api.ApiResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = Exception.class)
    ResponseEntity<ApiResponse> handlingException(Exception exception) {
        ApiResponse response = new ApiResponse();
        response.setCode(ErrorCode.UNCATEGORIZED.getCode());
        response.setMessage(ErrorCode.UNCATEGORIZED.getMessage());

        StackTraceElement[] stackTrace = exception.getStackTrace();
        log.error(exception.getMessage() + "==" + exception.getClass().getName() + ": " + stackTrace[0].toString());
        for (StackTraceElement element : stackTrace) {
            log.error(element.toString());
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    @ExceptionHandler(value = AppException.class)
    ResponseEntity<ApiResponse> handlingAppException(AppException exception) {
        ApiResponse response = new ApiResponse();
        response.setCode(exception.getErrorCode().getCode());
        response.setMessage(exception.getErrorCode().getMessage());

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    ResponseEntity<ApiResponse> handlingValidationException(MethodArgumentNotValidException exception) {
        FieldError fieldError = exception.getFieldError();
        String enumKey = (fieldError != null) ? fieldError.getDefaultMessage() : null;

        ErrorCode errorCode = null;

        ApiResponse response = new ApiResponse<>();

        if (enumKey == null) {
            response.setCode(ErrorCode.VALIDATION_ERROR_CODE_KEY_NOT_FOUND.getCode());
            response.setMessage(ErrorCode.VALIDATION_ERROR_CODE_KEY_NOT_FOUND.getMessage());
            return ResponseEntity.badRequest().body(response);
        }

        try {
            errorCode = ErrorCode.valueOf(enumKey);
            response.setCode(errorCode.getCode());
            response.setMessage(errorCode.getMessage());
        } catch (IllegalArgumentException e) {
            response.setCode(ErrorCode.WRONG_ERROR_CODE_KEY.getCode());
            response.setMessage(ErrorCode.WRONG_ERROR_CODE_KEY.getMessage());
        }

        return ResponseEntity.badRequest().body(response);
    }
}

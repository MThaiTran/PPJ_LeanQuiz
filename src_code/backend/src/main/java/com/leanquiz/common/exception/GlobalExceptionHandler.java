package com.leanquiz.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.leanquiz.common.api.ApiResponse;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = Exception.class)
    ResponseEntity<ApiResponse> handlingException(Exception exception) {
        ApiResponse response = new ApiResponse();
        response.setCode(ErrorCode.UNCATEGORIZED.getCode());
        response.setMessage(ErrorCode.UNCATEGORIZED.getMessage());

        ErrorEntity errorEntity =
                new ErrorEntity(exception.getMessage(), exception.getClass().getName(), exception.getStackTrace());
        response.setData(errorEntity);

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
        String enumKey = exception.getFieldError().getDefaultMessage();

        ErrorCode errorCode = null;

        ApiResponse response = new ApiResponse<>();

        if(enumKey == null) {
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

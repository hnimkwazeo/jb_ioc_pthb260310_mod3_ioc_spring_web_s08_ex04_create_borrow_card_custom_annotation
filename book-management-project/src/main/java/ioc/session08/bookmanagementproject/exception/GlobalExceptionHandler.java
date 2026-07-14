package ioc.session08.bookmanagementproject.exception;

import ioc.session08.bookmanagementproject.common.response.ApiResponse;
import ioc.session08.bookmanagementproject.common.response.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleResourceNotFound(ResourceNotFoundException ex, HttpServletRequest request) {
        ErrorResponse<String> errorDetails = new ErrorResponse<>(
                ex.getMessage(),
                request.getRequestURI(),
                LocalDateTime.now()
        );

        ApiResponse<Void> response = new ApiResponse<>(
                false,
                "Tài nguyên không tồn tại",
                null,
                errorDetails,
                HttpStatus.NOT_FOUND
        );

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        ErrorResponse<Map<String, String>> errorDetails = new ErrorResponse<>(
                errors,
                request.getRequestURI(),
                LocalDateTime.now()
        );

        ApiResponse<Void> response = new ApiResponse<>(
                false,
                "Dữ liệu gửi lên không hợp lệ!",
                null,
                errorDetails,
                HttpStatus.BAD_REQUEST
        );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGeneralException(Exception ex, HttpServletRequest request) {
        ErrorResponse<String> errorDetails = new ErrorResponse<>(
                ex.getMessage(),
                request.getRequestURI(),
                LocalDateTime.now()
        );

        ApiResponse<Void> response = new ApiResponse<>(
                false,
                "Đã có lỗi hệ thống xảy ra!",
                null,
                errorDetails,
                HttpStatus.INTERNAL_SERVER_ERROR
        );

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
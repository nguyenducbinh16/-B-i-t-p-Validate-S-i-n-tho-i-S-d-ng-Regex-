package com.recruitpro.exception;

import com.recruitpro.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationExceptions(
            MethodArgumentNotValidException ex) {

        // Bước 1: Tạo Map để chứa lỗi
        Map<String, String> errors = new HashMap<>();

        // Bước 2: Lặp qua tất cả lỗi validation
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            String fieldName = error.getField();      // Tên trường lỗi (vd: "fullName")
            String errorMessage = error.getDefaultMessage(); // Thông báo lỗi (vd: "Không được để trống")
            errors.put(fieldName, errorMessage);
        });

        // Bước 3: Tạo ApiResponse với dữ liệu là Map errors
        ApiResponse<Map<String, String>> response = new ApiResponse<>(
                "VALIDATION_FAILED",
                "Dữ liệu đầu vào không hợp lệ. Vui lòng kiểm tra lại.",
                errors
        );

        // Bước 4: Trả về HTTP 400 Bad Request
        return ResponseEntity.badRequest().body(response);
    }
}
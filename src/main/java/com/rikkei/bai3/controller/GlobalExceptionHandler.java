package com.rikkei.bai3.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> handleIllegalArgumentException(IllegalArgumentException e) {
        log.warn("Lỗi nghiệp vụ: {}", e.getMessage());
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleSystemError(Exception e) {
        log.error("Lỗi hệ thống: Bất kỳ lỗi hệ thống hoặc xung đột dữ liệu nào liên quan đến Database", e);
        return ResponseEntity.internalServerError().body("Lỗi hệ thống");
    }
}

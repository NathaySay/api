package com.demo;

import java.sql.SQLException;
import java.util.Locale;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {
    public record ApiError(int status, String error, String message) {
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiError> handleDataIntegrityViolation(DataIntegrityViolationException exception) {
        String sqlState = findSqlState(exception);
        String message = exception.getMostSpecificCause() == null
                ? exception.getMessage()
                : exception.getMostSpecificCause().getMessage();
        String normalized = message == null ? "" : message.toLowerCase(Locale.ROOT);

        if ("23505".equals(sqlState) || normalized.contains("duplicate") || normalized.contains("unique")) {
            return conflict("Duplicate key", "A record with this unique value already exists.");
        }
        if ("23503".equals(sqlState) || normalized.contains("foreign key") || normalized.contains("referential")) {
            return conflict("Foreign key violation",
                    "The record is referenced by another record or a referenced record does not exist.");
        }
        return conflict("Data integrity violation", "The request conflicts with a database constraint.");
    }

    private ResponseEntity<ApiError> conflict(String error, String message) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiError(HttpStatus.CONFLICT.value(), error, message));
    }

    private String findSqlState(Throwable throwable) {
        for (Throwable cause = throwable; cause != null; cause = cause.getCause()) {
            if (cause instanceof ConstraintViolationException violation) {
                return violation.getSQLException().getSQLState();
            }
            if (cause instanceof SQLException sqlException) {
                return sqlException.getSQLState();
            }
        }
        return null;
    }
}

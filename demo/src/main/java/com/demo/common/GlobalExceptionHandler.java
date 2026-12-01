package com.demo.common;

import java.sql.SQLException;
import java.util.Locale;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail handleDataIntegrityViolation(DataIntegrityViolationException ex) {
        String sqlState = findSqlState(ex);
        String message = ex.getMostSpecificCause() == null
                ? ex.getMessage()
                : ex.getMostSpecificCause().getMessage();
        String normalized = message == null ? "" : message.toLowerCase(Locale.ROOT);

        if ("23505".equals(sqlState) || normalized.contains("unique") || normalized.contains("duplicate")) {
            return problem(HttpStatus.CONFLICT, "Duplicate key",
                    "A record with this unique value already exists.");
        }
        if ("23503".equals(sqlState) || normalized.contains("foreign key") || normalized.contains("referential")) {
            return problem(HttpStatus.CONFLICT, "Foreign key violation",
                    "The record is referenced by another record or a referenced record does not exist.");
        }
        if ("23502".equals(sqlState) || "22001".equals(sqlState)) {
            return problem(HttpStatus.BAD_REQUEST, "Invalid data",
                    "A required value is missing or too long.");
        }
        return problem(HttpStatus.CONFLICT, "Data integrity violation",
                "The request conflicts with a database constraint.");
    }

    private ProblemDetail problem(HttpStatus status, String title, String detail) {
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(status, detail);
        pd.setTitle(title);
        return pd;
    }

    private String findSqlState(Throwable throwable) {
        for (Throwable cause = throwable; cause != null; cause = cause.getCause()) {
            if (cause instanceof ConstraintViolationException violation && violation.getSQLException() != null) {
                return violation.getSQLException().getSQLState();
            }
            if (cause instanceof SQLException sqlException) {
                return sqlException.getSQLState();
            }
        }
        return null;
    }
}
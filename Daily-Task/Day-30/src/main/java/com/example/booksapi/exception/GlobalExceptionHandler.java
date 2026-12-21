package com.example.booksapi.exception;

import com.example.booksapi.security.SecurityErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleValidation(
            MethodArgumentNotValidException exception,
            HttpServletRequest request) {
        ProblemDetail problem = problem(
            HttpStatus.BAD_REQUEST,
            "Request validation failed",
            request);
        List<FieldErrorDetail> errors = exception.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(this::toFieldError)
            .toList();
        problem.setProperty("fieldErrors", errors);
        return ResponseEntity.badRequest().body(problem);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ProblemDetail> handleNotFound(
            NoSuchElementException exception,
            HttpServletRequest request) {
        return response(HttpStatus.NOT_FOUND, exception.getMessage(), request);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatus(
            ResponseStatusException exception,
            HttpServletRequest request) {
        HttpStatus status = HttpStatus.valueOf(exception.getStatusCode().value());
        if (status == HttpStatus.UNAUTHORIZED) {
            return ResponseEntity.status(status).body(new SecurityErrorResponse(
                status.value(),
                "Unauthorized",
                exception.getReason() == null ? status.getReasonPhrase() : exception.getReason()));
        }
        return response(
            status,
            exception.getReason() == null ? status.getReasonPhrase() : exception.getReason(),
            request);
    }

    @ExceptionHandler({
        IllegalArgumentException.class,
        IllegalStateException.class,
        DataIntegrityViolationException.class,
        OptimisticLockingFailureException.class
    })
    public ResponseEntity<ProblemDetail> handleConflict(
            RuntimeException exception,
            HttpServletRequest request) {
        HttpStatus status = exception instanceof IllegalArgumentException
            ? HttpStatus.BAD_REQUEST
            : HttpStatus.CONFLICT;
        return response(status, exception.getMessage(), request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> handleUnexpected(
            Exception exception,
            HttpServletRequest request) {
        return response(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "An unexpected error occurred",
            request);
    }

    private FieldErrorDetail toFieldError(FieldError error) {
        return new FieldErrorDetail(
            error.getField(),
            error.getDefaultMessage() == null ? "Invalid value" : error.getDefaultMessage());
    }

    private ResponseEntity<ProblemDetail> response(
            HttpStatus status,
            String detail,
            HttpServletRequest request) {
        return ResponseEntity.status(status)
            .body(problem(status, detail, request));
    }

    private ProblemDetail problem(
            HttpStatus status,
            String detail,
            HttpServletRequest request) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setInstance(URI.create(request.getRequestURI()));
        return problem;
    }
}

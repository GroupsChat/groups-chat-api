package com.groups.chat.groups_chat.controller.advice;

import com.groups.chat.groups_chat.exception.ApiException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Converts application, validation and persistence errors into consistent Problem Details.
 *
 * <p>Handlers expose stable status and application error codes while avoiding persistence details
 * and framework exception messages in client responses. This keeps the HTTP error contract
 * consistent across controller and security-layer failures.
 */
@RestControllerAdvice
public class ApiExceptionHandler {

  /** Maps a domain/API exception to its configured status and application error code. */
  @ExceptionHandler(ApiException.class)
  ResponseEntity<ProblemDetail> handleApiException(ApiException exception) {
    ProblemDetail problem =
        ProblemDetail.forStatusAndDetail(exception.getStatus(), exception.getMessage());
    problem.setTitle(exception.getCode());
    problem.setProperty("code", exception.getCode());
    return ResponseEntity.status(exception.getStatus())
        .contentType(org.springframework.http.MediaType.APPLICATION_PROBLEM_JSON)
        .body(problem);
  }

  /** Maps bean-validation failures to a client-visible validation problem. */
  @ExceptionHandler(MethodArgumentNotValidException.class)
  ResponseEntity<ProblemDetail> handleValidation(MethodArgumentNotValidException exception) {
    ProblemDetail problem =
        ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Request validation failed");
    problem.setTitle("VALIDATION_ERROR");
    problem.setProperty("code", "VALIDATION_ERROR");
    return ResponseEntity.badRequest()
        .contentType(org.springframework.http.MediaType.APPLICATION_PROBLEM_JSON)
        .body(problem);
  }

  /** Maps malformed or unreadable request bodies to a validation problem. */
  @ExceptionHandler(HttpMessageNotReadableException.class)
  ResponseEntity<ProblemDetail> handleUnreadableBody(HttpMessageNotReadableException exception) {
    ProblemDetail problem =
        ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Request body is invalid");
    problem.setTitle("VALIDATION_ERROR");
    problem.setProperty("code", "VALIDATION_ERROR");
    return ResponseEntity.badRequest()
        .contentType(org.springframework.http.MediaType.APPLICATION_PROBLEM_JSON)
        .body(problem);
  }

  /** Maps persistence constraint conflicts to an HTTP conflict problem. */
  @ExceptionHandler(DataIntegrityViolationException.class)
  ResponseEntity<ProblemDetail> handleDataConflict(DataIntegrityViolationException exception) {
    ProblemDetail problem =
        ProblemDetail.forStatusAndDetail(
            HttpStatus.CONFLICT, "The request conflicts with existing data");
    problem.setTitle("CONFLICT");
    problem.setProperty("code", "CONFLICT");
    return ResponseEntity.status(HttpStatus.CONFLICT)
        .contentType(org.springframework.http.MediaType.APPLICATION_PROBLEM_JSON)
        .body(problem);
  }
}

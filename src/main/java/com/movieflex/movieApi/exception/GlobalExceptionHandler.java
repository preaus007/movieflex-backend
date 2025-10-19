package com.movieflex.movieApi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(NotFoundException.class)
    public ProblemDetail handleResourceNotFound(NotFoundException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());

        problem.setTitle("File Not Found");
        problem.setProperty("errorCode", "FILE_NOT_FOUND");
        problem.setProperty("timestamp", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));

        return problem;
    }

    @ExceptionHandler(FileAlreadyExistsException.class)
    public ProblemDetail handleFileAlreadyExists(FileAlreadyExistsException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());

        problem.setTitle("File Upload Conflict");
        problem.setProperty("errorCode", "FILE_ALREADY_EXISTS");
        problem.setProperty("timestamp", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        problem.setProperty("suggestion", "Try renaming the file or deleting the existing one before upload.");

        return problem;
    }
}

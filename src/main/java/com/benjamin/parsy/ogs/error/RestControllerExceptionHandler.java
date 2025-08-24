package com.benjamin.parsy.ogs.error;

import com.benjamin.parsy.ogs.shared.exception.OgsRestException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.LinkedHashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class RestControllerExceptionHandler {

    @ExceptionHandler(OgsRestException.class)
    public ResponseEntity<ErrorDto> handleOgsException(OgsRestException ex) {
        return new ResponseEntity<>(ErrorDto.builder()
                .message(ex.getMessage())
                .build(),
                ex.getStatus()
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> handleException(Exception ex) {

        log.error("An unexpected error has occurred", ex);

        return ResponseEntity.internalServerError().body(ErrorDto.builder()
                .message("An unexpected error has occurred")
                .build());
    }

    @ExceptionHandler({
            MethodArgumentTypeMismatchException.class,
            MissingPathVariableException.class
    })
    public ResponseEntity<ErrorDto> handleMethodArgumentTypeMismatchException(Exception ex) {

        String parameterName = switch (ex) {
            case MethodArgumentTypeMismatchException e -> e.getName();
            case MissingPathVariableException e -> e.getVariableName();
            default -> "unknown";
        };

        log.error("An error with the '{}' argument has occurred", parameterName, ex);

        String message = String.format("Invalid value for parameter '%s'", parameterName);

        return ResponseEntity.internalServerError().body(ErrorDto.builder()
                .message(message)
                .build());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDto> handleValidationException(MethodArgumentNotValidException ex) {

        Map<String, String> details = new LinkedHashMap<>();
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            details.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        return ResponseEntity.badRequest().body(ErrorDto.builder()
                .message("There are errors in the body of the request")
                .details(details)
                .build());
    }

}

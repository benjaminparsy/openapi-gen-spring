package com.benjamin.parsy.ogs.error;

import com.benjamin.parsy.ogs.shared.exception.OgsRestException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@Slf4j
@RestControllerAdvice
public class RestControllerExceptionHandler {

    @ExceptionHandler(OgsRestException.class)
    public ResponseEntity<ErrorDto> handleOgsException(OgsRestException ex) {
        return new ResponseEntity<>(new ErrorDto(ex.getMessage()), ex.getStatus());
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

}

package com.benjamin.parsy.ogs.shared.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

public class OgsRestException extends RuntimeException {

    @Getter
    private final HttpStatus status;

    public OgsRestException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

}

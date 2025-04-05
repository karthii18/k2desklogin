package com.ideaux.kdesk.login.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class DuplicateRecordException extends ResponseStatusException {
    public DuplicateRecordException(String message) {
        super(HttpStatus.CONFLICT,message);
    }
}

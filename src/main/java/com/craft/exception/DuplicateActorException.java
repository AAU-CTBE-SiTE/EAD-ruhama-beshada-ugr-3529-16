package com.craft.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class DuplicateActorException extends RuntimeException {

    public DuplicateActorException(int id) {
        super("Actor with id " + id + " already exists");
    }

}
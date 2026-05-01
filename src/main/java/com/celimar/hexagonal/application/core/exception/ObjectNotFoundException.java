package com.celimar.hexagonal.application.core.exception;

public class ObjectNotFoundException extends ApplicationException {
    public ObjectNotFoundException(String id) {
        super("Object with "+id+" not found.");
    }
}

package com.centerpark.registrations.exception;

public class DuplicateResourceException extends RuntimeException {

    private final String resource;
    private final String field;

    public DuplicateResourceException(String resource, String field, String value) {
        super("%s já está em uso: %s=%s".formatted(resource, field, value));
        this.resource = resource;
        this.field = field;
    }

    public String getResource() { return resource; }
    public String getField() { return field; }
}

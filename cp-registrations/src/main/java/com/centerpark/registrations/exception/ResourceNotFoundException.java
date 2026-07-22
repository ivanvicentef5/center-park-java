package com.centerpark.registrations.exception;

public class ResourceNotFoundException extends RuntimeException {

    private final String resource;
    private final String field;

    public ResourceNotFoundException(String resource, String field, Object value) {
        super("%s não encontrado: %s=%s".formatted(resource, field, value));
        this.resource = resource;
        this.field = field;
    }

    public String getResource() { return resource; }
    public String getField() { return field; }
}

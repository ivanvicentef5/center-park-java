package com.centerpark.manager.exception;
public class ResourceNotFoundException extends RuntimeException { public ResourceNotFoundException(String r, String f, Object v) { super(r+" não encontrado: "+f+"="+v); } }

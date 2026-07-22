package com.centerpark.payable.exception;
public class ResourceNotFoundException extends RuntimeException { public ResourceNotFoundException(String r, String f, Object v) { super(r+" não encontrado: "+f+"="+v); } }

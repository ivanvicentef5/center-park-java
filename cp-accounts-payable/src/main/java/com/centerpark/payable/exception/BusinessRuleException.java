package com.centerpark.payable.exception;
public class BusinessRuleException extends RuntimeException { public BusinessRuleException(String m, String c) { super(m); } public String getCode() { return "business_error"; } }

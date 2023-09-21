package com.young.requestlimit.exception;

public class RequestLimitException extends RuntimeException {
    public RequestLimitException(String msg) {
        super(msg);
    }
}

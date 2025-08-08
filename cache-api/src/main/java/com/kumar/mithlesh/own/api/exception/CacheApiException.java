package com.kumar.mithlesh.own.api.exception;

public class CacheApiException extends Exception {
    public CacheApiException(String message) {
        super(message);
    }
    public CacheApiException(String message, Throwable cause) {
        super(message, cause);
    }
}

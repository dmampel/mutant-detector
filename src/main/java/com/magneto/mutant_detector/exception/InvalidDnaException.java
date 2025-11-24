package com.magneto.mutant_detector.exception;

public class InvalidDnaException extends RuntimeException {

    public InvalidDnaException(String message) {
        super(message);
    }

    public InvalidDnaException(String message, Throwable cause) {
        super(message, cause);
    }
}

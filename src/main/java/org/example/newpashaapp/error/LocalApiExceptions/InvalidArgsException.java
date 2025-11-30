package org.example.newpashaapp.error.LocalApiExceptions;

public class InvalidArgsException extends RuntimeException {
    public InvalidArgsException(String message) {
        super(message);
    }
}

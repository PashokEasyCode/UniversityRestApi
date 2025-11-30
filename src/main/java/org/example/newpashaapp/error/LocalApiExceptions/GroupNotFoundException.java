package org.example.newpashaapp.error.LocalApiExceptions;

public class GroupNotFoundException extends RuntimeException {

    public GroupNotFoundException(String message) {
        super(message);
    }
}

package org.example.exceptions;

public class InvalidAssigneeException extends RuntimeException {
    public InvalidAssigneeException(String message) {
        super(message);
    }
}

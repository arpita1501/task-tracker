package org.example.exceptions;

public class FileNotFoundCustomException extends Exception {
    public FileNotFoundCustomException(String msg) {
        super(msg);
    }
}

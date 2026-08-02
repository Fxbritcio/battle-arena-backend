package com.example.parcialtresprogra.exception;

/** Se lanza cuando el username o la contrasena proporcionados no son correctos. */
public class CredencialesInvalidasException extends RuntimeException {
    public CredencialesInvalidasException(String message) {
        super(message);
    }
}

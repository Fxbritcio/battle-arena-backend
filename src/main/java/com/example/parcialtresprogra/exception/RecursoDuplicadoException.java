package com.example.parcialtresprogra.exception;

/** Se lanza cuando se intenta registrar un username o gamer tag que ya existe. */
public class RecursoDuplicadoException extends RuntimeException {
    public RecursoDuplicadoException(String message) {
        super(message);
    }
}

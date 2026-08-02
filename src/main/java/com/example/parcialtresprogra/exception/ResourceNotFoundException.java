package com.example.parcialtresprogra.exception;

/** Se lanza cuando se intenta consultar/registrar informacion que no existe (jugador, partida, etc). */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

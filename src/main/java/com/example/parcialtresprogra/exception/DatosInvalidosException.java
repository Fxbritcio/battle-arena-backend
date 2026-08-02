package com.example.parcialtresprogra.exception;

/** Se lanza cuando los datos recibidos no son validos para procesar una operacion (ej. partida invalida). */
public class DatosInvalidosException extends RuntimeException {
    public DatosInvalidosException(String message) {
        super(message);
    }
}

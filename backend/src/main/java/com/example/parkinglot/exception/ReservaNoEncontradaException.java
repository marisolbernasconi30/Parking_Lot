package com.example.parkinglot.exception;

public  class ReservaNoEncontradaException extends RuntimeException {

        public ReservaNoEncontradaException(Long id) {
        super("Reserva no encontrada: " + id);
    }
}

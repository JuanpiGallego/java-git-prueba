package org.example;

public class SuperaCapacidadException extends RuntimeException {
    public SuperaCapacidadException() {
        super("Avion no agregado por capacidad insuficiente en el aeropuerto");
    }
}

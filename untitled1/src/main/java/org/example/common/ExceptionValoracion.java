package org.example.common;

public class ExceptionValoracion extends RuntimeException {
    public ExceptionValoracion(String message) {
        super(message);
    }

    public ExceptionValoracion() {
        super("Fuera de rango de Valoracion deberia estar entre 1 y 5");
    }
}

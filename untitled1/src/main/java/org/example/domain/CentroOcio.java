package org.example.domain;

import org.example.common.ExceptionPrecio;

import java.util.ArrayList;

public abstract class CentroOcio {
    String nombre;
    double precioEntrada;
    String provincia;
    int anyoConst;
    String correo;
    int valoraciones;

    public CentroOcio(String nombre, double precioEntrada, int anyoConst, String provincia, String correo, int valoraciones) {
        this.nombre = nombre;
        this.precioEntrada = precioEntrada;
        this.anyoConst = anyoConst;
        this.provincia = provincia;
        this.correo = correo;
        this.valoraciones = valoraciones;
    }

    public abstract  double precioEntrada(int edad, boolean festivo);
}

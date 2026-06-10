package org.example.domain;

import lombok.*;
import org.example.common.Comprobaciones;
import org.example.common.ExceptionPrecio;
import org.example.common.ExceptionValoracion;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@ToString
//encapsular private o protected
public class Zoologico extends CentroOcio {
    private List<String> servicios;

    public Zoologico(String nombre, double precioEntrada, String provincia, int anyoConst, String correo, int valoraciones, int edad, List<String> servicios) throws ExceptionPrecio, ExceptionValoracion {
        super(nombre);
        Comprobaciones.comprobarRangoPreciosZoologico(precioEntrada);
        this.servicios = servicios;
    }

    public double precioEntrada(int edad, boolean festivo) {
        double precioReal = precioEntrada;


        if (festivo) {
            precioReal = 100 * 1.30;
        }
        if (edad <= 7) {
            precioReal = 0;
        }
        return 0;
    }
}

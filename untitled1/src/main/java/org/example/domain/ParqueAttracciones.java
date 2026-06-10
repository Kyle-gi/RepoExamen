package org.example.domain;

import lombok.*;
import org.example.common.Comprobaciones;
import org.example.common.ExceptionPrecio;
import org.example.common.ExceptionValoracion;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString


public class ParqueAttracciones extends CentroOcio{
    //encapsular private protected



    public ParqueAttracciones(String nombre, double precioEntrada, String provincia, int anyoConst, String correo, int valoraciones, int edad) throws ExceptionPrecio, ExceptionValoracion {
        this.nombre = nombre;
        Comprobaciones.comprobarRangoPreciosParqueAtracciones(precioEntrada);
        Comprobaciones.comprobarRangoValoracion(valoraciones);
        this.precioEntrada = precioEntrada;
        this.provincia = provincia;
        this.anyoConst = anyoConst;
        this.correo = correo;
        this.valoraciones = valoraciones;
        this.edad = edad;
    }

    public double precioEntrada(int edad, boolean festivo) {

        if (festivo){
            precioEntrada = 100 * 1.40;
        }
        if (edad > 65) {
            precioEntrada = 0;
        }
        return 0;
    }
}

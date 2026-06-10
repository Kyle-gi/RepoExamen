package org.example.common;

public class Comprobaciones {
    public static void comprobarRangoPreciosParqueAtracciones(double precio) throws ExceptionPrecio {
        if (precio < 15 || precio >25)
            throw new ExceptionPrecio();
    }
    //igual para el zoo, diferente rango

    public static void comprobarRangoPreciosZoologico(double precio) throws ExceptionPrecio {
        if (precio < 10 || precio > 20)
            throw new ExceptionPrecio();
    }

    public static void comprobarRangoValoracion(int valoracion)  throws ExceptionValoracion {
        if (valoracion < 1 || valoracion > 5) {
            throw new ExceptionValoracion();
        }
    }
}

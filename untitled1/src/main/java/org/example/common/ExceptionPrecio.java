package org.example.common;

public class ExceptionPrecio extends Exception{
    public ExceptionPrecio(String msg){
        super(msg);
    }
    public ExceptionPrecio(){
        super("El precio está fuera de rango cambia y introduce otro precio");
    }
}

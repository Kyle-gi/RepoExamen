package org.example.dao;

import org.example.common.ExceptionPrecio;
import org.example.domain.CentroOcio;
import org.example.domain.ParqueAttracciones;
import org.example.domain.Zoologico;

import java.util.List;

public class Database {
    private List<CentroOcio> centros;

    public Database(List<CentroOcio> centros) {
        this.centros = centros;
    }
    public Database() throws ExceptionPrecio {

        centros.add(new Zoologico("Jurrasic", 12.00, "Madrid", 2012, "kiarash.adf@gmail.com", 5, 20));
        centros.add(new Zoologico("SamuZoo",  15.00, "Valencia", 2015, "kiarash.vpc@gmail.com", 5, 20));
        centros.add(new Zoologico("KyleZoo", 20.00, "Barcelona", 2020, "vbox.d@gmail.com", 3, 12));
        centros.add(new Zoologico("GorkaZoo", 17.20, "Extremadura", 2010, "gorka.dick@gmail.com", 4, 5));
        centros.add(new ParqueAttracciones("Parqie1", 15.00, "Madrid", 2009, "samu@gmail.com", 5, 17));
        centros.add(new ParqueAttracciones("Parqie2", 16.00, "Barcelona", 2020, "dood@gmail.com", 5, 15));
        centros.add(new ParqueAttracciones("Parqie3", 17.00, "Valencia", 2015, "hello@gmail.com", 5, 13));
        centros.add(new ParqueAttracciones("Parqie4", 20.00, "Andalucia", 1967, "nop@gmail.com", 5, 20));

    }
}

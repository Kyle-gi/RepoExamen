package org.example;

import org.example.domain.ParqueAttracciones;
import org.example.domain.Zoologico;
import org.example.domain.CentroOcio;
import org.example.common.ExceptionPrecio;

import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    public static void menuUser() throws ExceptionPrecio {
        ArrayList<ParqueAttracciones> parq = new ArrayList<>();
        ArrayList<CentroOcio> centroOcio = new ArrayList<>();
        ArrayList<Zoologico> zoologico = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int option = 0;

        do {
            System.out.println("===Menu del CentrosOcios y Zoologico===");
            System.out.println("========Seleccionar una opcion========");
            System.out.println("1. Listar Centros");
            System.out.println("2. Listado ordenado");
            System.out.println("3. Añadir centro");
            System.out.println("4. Consultar centros de ocio");
            System.out.println("5. Añadir servicio a la lista de servicios del zoológico");
            System.out.println("6. Colleccion ordenado del parques");
            System.out.println("7. Eliminar los centros");
            System.out.println("8. Volcar informacion a un fichero texto");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    System.out.println("El centro que quiere añadir es el parque o un zoologico? : ");
                    String centro = sc.nextLine();;
                    System.out.println("Introduce el nombre del centro: ");
                    sc.nextLine();
                    String nombre = sc.nextLine();
                    System.out.println("Introduce el precio entrada: ");
                    double precioEntrada = sc.nextInt();
                    System.out.println("Introduce la provincia: ");
                    sc.nextLine();
                    String provincia = sc.nextLine();
                    System.out.println("Introduce el año de construccion: ");
                    int anyoConst = sc.nextInt();
                    System.out.println("Introduce el correo: ");
                    sc.nextLine();
                    String correo = sc.nextLine();
                    System.out.println("El valoracion? ");
                    int valoracion = sc.nextInt();
                    System.out.println("Edad minima para entrada: ");
                    int edad = sc.nextInt();
                    
                    if (centro.equalsIgnoreCase("Zoologico")) {
                        Zoologico zoo = new Zoologico(nombre, precioEntrada, provincia, anyoConst, correo, valoracion, edad);
                        zoologico.add(zoo);
                    }
                    else if (centro == "Parques") {
                        ParqueAttracciones parque = new ParqueAttracciones(nombre, precioEntrada, provincia, anyoConst, correo, valoracion, edad);
                        parq.add(parque);
                    }
                    else {
                        System.out.println("Invalido");
                    }
                    break;
            }
        } while(option != 0);

    }
}

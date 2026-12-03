/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.examenra2;

import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author gianp
 */
public class ExamenRA2 {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){

        ArrayList<String> equipo = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            equipo.add("");
        }

        int opc;
        do {
            opc = menu();
            switch (opc) {
                case 1:
                    añadirjugador(equipo);
                    ;
                    break;
                case 2:
                    eliminarjugador(equipo);
                    ;
                    break;
                case 3:
                    equiporeverso(equipo)
                   ;
                    break;
                case 4:
                    
                    ;
                    break;
                case 5:
                    System.out.println("Saliendo del menu");
                    break;

            }

        } while (opc != 5);
    }

    public static int menu() {
        int opc;

        System.out.println("1. Añadir jugador");
        System.out.println("2. Eliminar jugador");
        System.out.println("3. Mostrar equipo en orden inverso");
        System.out.println("4. Calcular porcentaje de equipo completo");
        System.out.println("5. Salir");
        System.out.print("Opcion: ");

        opc = scanner.nextInt();

        return opc;

    }
    public static int leerNumero() {
        int numero;

        try {
            numero = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            numero = -1;
        }

        return numero;
    }

    public static void añadirjugador(String[] equipo) {
        int posicion;
        String nombre;

        System.out.print("Introduce una posicion (1-5): ");
        posicion = leerNumero();

        if (posicion < 1 || posicion > equipo.length) {
            System.out.println("Posicion incorrecta");
        } else if (equipo[posicion - 1] != null) {
            System.out.println("La posicion esta ocupada");
        } else {
            System.out.print("Introduce el nombre del jugador: ");
            nombre = scanner.nextLine().trim();

            if (nombre.isEmpty()) {
                System.out.println("Nombre no valido");
            } else {
                equipo[posicion - 1] = nombre;
                System.out.println("Jugador añadido correctamente");
            }
        }
    }
 public static boolean encontrarjugador(String[] equipo, String nombre) {
        int posicion = -1;

        for (int i = 0; i < equipo.length; i++) {
            if (equipo[i] != null &&
                    equipo[i].equalsIgnoreCase(nombre)) {
                posicion = i;
                break;
            }
        }

        return false;
    }
    public static int buscarHueco(String[] equipo) {
        int posicion = -1;

        for (int i = 0; i < equipo.length; i++) {
            if (equipo[i] == null) {
                posicion = i;
                break;
            }
        }

        return posicion;
    }
     public static boolean eliminarjugador(String[] equipo) {
        int posicion;

        System.out.print("Posicion que quieres eliminar: ");
        posicion = leerNumero();

        if (posicion < 1 || posicion > equipo.length) {
            System.out.println("Posicion incorrecta");
        } else if (equipo[posicion - 1] == null) {
            System.out.println("La posicion esta vacia");
        } else {
            equipo[posicion - 1] = null;
            System.out.println("Jugador eliminado, la posicion " + posicion + " esta libre" );
        }
        return false;
    }
     public static void equiporeverso(String[] equipo) {
         int cantidad = 0;

        for (int i = 0; i < equipo.length; i++) {
            if (equipo[i] != null) {
                System.out.println("- " + equipo[4] + equipo[3] + equipo[2] + equipo [1] + equipo [0]);
                cantidad++;
            }
        }

        if (cantidad == 0) {
            System.out.println("El equipo esta vacio");
     }

     }
     public static void porcentajeequipo(String[] equipo){
         
     }
}
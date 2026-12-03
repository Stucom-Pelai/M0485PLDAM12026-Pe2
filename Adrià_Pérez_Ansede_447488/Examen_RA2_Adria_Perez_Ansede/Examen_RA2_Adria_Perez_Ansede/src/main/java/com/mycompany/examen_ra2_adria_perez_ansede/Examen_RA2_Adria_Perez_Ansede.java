/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.examen_ra2_adria_perez_ansede;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author perez
 */
public class Examen_RA2_Adria_Perez_Ansede {

    public static void main(String[] args) {
        ArrayList<String> baloncesto = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            baloncesto.add("");
        }
        int opc;
        do {
            opc = menu();
            switch (opc) {
                case 1:
                    int nuevaPosicionJugador = posicionJugador();
                    String nuevoJugador = nombreJugador();

                    boolean añadido = añadirJugador(baloncesto, nuevaPosicionJugador, nuevoJugador);
                    break;
                case 2:
                    nuevaPosicionJugador = eliminarJugadorPosicion();
                    boolean eliminado = eliminarJugador(baloncesto, nuevaPosicionJugador);
                    break;
                case 3:
                    mostrarEqupoInverso(baloncesto);
                    break;
                case 4:
                    calculoPorcentajeEquipo(baloncesto);
                    break;
                case 5:
                    baloncesto.clear();
                    System.out.println("Saliendo del programa...");
                    break;
            }
        } while (opc != 5);

    }

    public static int menu() {
        Scanner sc = new Scanner(System.in);
        int opc;

        do {
            System.out.println("------------[EQUIPO]------------");
            System.out.println("1. Añadir jugador");
            System.out.println("2. Eliminar jugador");
            System.out.println("3. Mostrar el equipo en orden inverso");
            System.out.println("4. Calcular el porcentaje de equipo completo");
            System.out.println("5. Salir");
            System.out.println("-----------------------------------");
            System.out.println("Elige una opcion: (1-5)");

            opc = sc.nextInt();

            if (opc < 1 || opc > 5) {
                System.out.println("Opcion no valida. Intentalo de nuevo. (1-5)");
            }

        } while (opc < 1 || opc > 5);

        return opc;
    }

    public static boolean añadirJugador(ArrayList<String> baloncesto, int nuevaPosicionJugador, String nuevoJugador) {

        if (!baloncesto.get(nuevaPosicionJugador - 1).equalsIgnoreCase("")) {
            System.out.println("La posicion " + nuevaPosicionJugador + " ya esta ocupada!!");
            return false;
        } else {
            baloncesto.set(nuevaPosicionJugador - 1, nuevoJugador);
            System.out.println("Jugador, jugadora " + nuevoJugador + " añadido en la posicion " + nuevaPosicionJugador);
            return true;
        }

    }

    public static boolean eliminarJugador(ArrayList<String> baloncesto, int nuevaPosicionJugador) {

        if (nuevaPosicionJugador < 1 || nuevaPosicionJugador > 5) {
            System.out.println("Posicion incorrecta porfavor seleccione una valida: (1-5)");
            return false;
        } else if (!baloncesto.get(nuevaPosicionJugador).equalsIgnoreCase("")) {
            baloncesto.set(nuevaPosicionJugador, "");
            System.out.println("Jugador eliminado. La posicion " + nuevaPosicionJugador + " ahora esta libre!");
            return true;

        } else {
            System.out.println("La posicion " + nuevaPosicionJugador + " ya estaba libre.");
            return false;
        }

    }

    public static void mostrarEqupoInverso(ArrayList<String> baloncesto) {
        System.out.print("Equipo: ");
        
        for (int i = 5; i > 0; i--) {
            if (!baloncesto.get(i - 1).equalsIgnoreCase("")) {
                System.out.print(baloncesto.get(i - 1) + ", ");
            }

        }
        System.out.println();

    }

    public static void calculoPorcentajeEquipo(ArrayList<String> baloncesto) {
        int ocupada = 0;
        for (int i = 0; i < baloncesto.size(); i++) {
            if (!baloncesto.get(i).equalsIgnoreCase("")) {
                ocupada++;
            }
        }
        double porcentaje = ((double) ocupada / (double) baloncesto.size()) * 100;
        System.out.println("El equipo esta completo al " + porcentaje + "%");

    }

    public static int posicionJugador() {
        Scanner sc = new Scanner(System.in);

        System.out.println("En que posicion desea añadir al nuevo jugador?");
        int nuevaPosicionJugador = sc.nextInt();

        return nuevaPosicionJugador;
    }

    public static String nombreJugador() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Que jugador desea añadir al equipo de baloncesto?");
        String nuevoJugador = sc.nextLine();

        return nuevoJugador;
    }

    public static int eliminarJugadorPosicion() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Que posicion desea consultar para eliminar al jugador??");
        int eliminarJugadorPosicion = sc.nextInt();

        return eliminarJugadorPosicion;
    }

}

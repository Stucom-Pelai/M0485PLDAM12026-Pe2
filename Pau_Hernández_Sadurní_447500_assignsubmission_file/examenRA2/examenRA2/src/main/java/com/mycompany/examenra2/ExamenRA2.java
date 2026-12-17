/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.examenra2;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author pauhe
 */
public class ExamenRA2 {
//equipo baloncesto 5 posiciones guardando dentro del array list al inicializar la cadena vacia "" usando un bucle 
//opc 1 añadir jugador si la posicion (1-5 esta libre) añadimos nombre jugador  y retorna true si se pudo añadir  y si esta ocupada que devuelva false 

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> baloncesto = new ArrayList<String>();
        for (int i = 0; i < 5; i++) {
            baloncesto.add("");
        }

        int opc;

        do {

            System.out.println("--------------------------");
            System.out.println("Aqui tienes tus opciones para la Pokedex:");
            System.out.println("  1. Anadir Jugador:");
            System.out.println("   2. Eliminar Jugador:");
            System.out.println("   3. Mostrar el equipo en inverso");
            System.out.println("  4.Calcular porcentaje de equipo completo: ");
            System.out.println("  5. Salir: ");
            System.out.println("--------------------------");
            System.out.printf("Escribe aqui tu opcion: ");
            opc = scanner.nextInt();
            if (opc < 1 || opc > 5) {
                System.out.println("Error: La posicion debe estar entre 1 y 5.");
            }
            switch (opc) {
                case 1:
                    anadirJugador(baloncesto);
                    break;
                case 2:
                    eliminarJugador(baloncesto);
                    break;
                case 3:
                    mostrarEquipoInverso(baloncesto);
                    break;
                case 4:
                    calcularPorcentajeEquipo(baloncesto);

                    break;

                case 5:
                    Salir(baloncesto);
                    break;

            }
        } while (opc != 5);
        System.out.println("");

    }

    public static boolean anadirJugador(ArrayList<String> baloncesto) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Escribe la posicion donde quieres guardar este jugador (1 al 5):");
        int posicion = scanner.nextInt();
        scanner.nextLine();

        if (posicion < 1 || posicion > 5) {
            System.out.println("Error: La posicion debe estar entre 1 y 5.");
            return false;
        }

        int indice = posicion - 1;

        if (baloncesto.get(indice).equals("")) {
            System.out.println("Escribe el nombre del jugador que quieres anadir:");
            String jugador = scanner.nextLine();

            baloncesto.set(indice, jugador);
            System.out.println("Jugador anadido con exito!");
            System.out.println(baloncesto);
            return true;
        } else {

            System.out.println("La posición ya esta ocupada por: " + baloncesto.get(indice));
            return false;
        }
    }

    public static void eliminarJugador(ArrayList<String> baloncesto) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escribe la posicion donde quieres eliminar a este jugador (1 al 5):");
        int posicion = scanner.nextInt();
        scanner.nextLine();
        int indice = posicion - 1;

        if (posicion < 1 || posicion > 5) {
            System.out.println("Error: La posicion debe estar entre 1 y 5.");

        }
        if (!baloncesto.get(indice).equals("")) {
            String jugadorEliminado = baloncesto.get(indice);

            baloncesto.set(indice, "");
            System.out.println("Jugador '" + jugadorEliminado + "' eliminado con exito de la posicion " + posicion);
            System.out.println(baloncesto);
        } else {
            System.out.println("La posición " + posicion + " ya está vacia.");
        }
    }

    private static void mostrarEquipoInverso(ArrayList<String> baloncesto) {
        System.out.println("-- Mostramos el quipo en orden inverso :-- ");

        for (int i = 0; i < baloncesto.size(); i++) {

            System.out.println(baloncesto);
        }
    }

    public static void calcularPorcentajeEquipo(ArrayList<String> baloncesto) {

        for (int i = 0; i < baloncesto.size(); i++) {
           
           
            System.out.println("Tienes " + i++ + "posiciones ocupadas");

        }
        


    }

    public static void Salir(ArrayList<String> baloncesto) {
        baloncesto.clear();
        System.out.println("Se ha vaciado el el quipo de baloncesto!");
        System.out.println("Has salido del programa correcamente !");
    }
}

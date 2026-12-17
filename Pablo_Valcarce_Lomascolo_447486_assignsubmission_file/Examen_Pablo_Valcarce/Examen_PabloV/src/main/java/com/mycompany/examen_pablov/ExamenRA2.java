/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.examen_pablov;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author vlpab
 */
public class ExamenRA2 {

    /**
     * @param args the command line arguments
     */
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // TODO code application logic here
        ArrayList<String> array = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            array.add("");
        }

        int opc;
        do {
            mostrarJugador(array);
            opc = menu();
            switch (opc) {
                case 1:
                    añadirJugador(array);
                    break;
                case 2:
                    eliminarJugador(array);
                    break;
                case 3:
                    mostrarEquipo(array);
                    break;
                case 4:
                    //calcularPorcentaje(array);
                    break;

            }

        } while (opc != 0);

    }

    private static int menu() {
        System.out.println("1. Añadir jugador");
        System.out.println("2. Eliminar jugador");
        System.out.println("3. Mostrar equipo");
        System.out.println("4. Calcular porcentaje");
        System.out.println("0. Salir");

        System.out.print("Que opcion desea elegir? ");
        int opc = sc.nextInt();
        return opc;
    }

    private static void añadirJugador(ArrayList<String> array) {
        System.out.print("En que posición desea colocarlo? ");
        int posicion = sc.nextInt() -1;
        sc.nextLine();

        if (posicion < 0 || posicion > array.size()) {
            System.out.println("Posicion fuera de los limites");
            return;
        }

        System.out.print("Que nombre desea ponerle? ");
        String nombre = sc.nextLine();
        if (array.get(posicion).equals("")) {
            array.set(posicion, nombre);
            System.out.println("Jugador " + nombre + " añadido a la posición " + posicion);
        } else {
            System.out.println("La posición " + posicion + " ya esta ocupada");
        }
    }

    private static void eliminarJugador(ArrayList<String> array) {
        System.out.println("Que posición desea eliminar?");
        int posicion = sc.nextInt();

        if (posicion < 0 || posicion > array.size()) {
            System.out.println("Posicion fuera de los limites");
            return;
        }

        if (array.get(posicion).equals("")) {
            System.out.println("Jugador eliminado. La posicion " + posicion + " ahora esta libre");
        } else {
            System.out.println("La posicion " + posicion + " ya estaba libre");
            array.set(posicion, "");
        }
    }

    private static void mostrarJugador(ArrayList<String> array) {
        for (int i = 0; i < array.size(); i++) {
            System.out.println(array.get(i));
        }

    }

    private static void mostrarEquipo(ArrayList<String> array) {
        String equipo = "";

        for (int i = array.size() - 1; i >= 0; i--) {
            if (!array.get(i).equals("")) {
                if (!equipo.equals("")) {
                    equipo = equipo + ", ";
                }
                equipo = equipo + array.get(i);
            }
        }
        System.out.println("Equipo: " + equipo);
        
    }

}

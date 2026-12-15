/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.examenpr2;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Lenovo
 */
public class ExamenRA2 {

     static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<String> equipo = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            equipo.add("");
        }

        int opcion;
        do {
            System.out.println("\n GESTIÓN DEL EQUIPO");
            System.out.println("1. Añadir jugador");
            System.out.println("2. Eliminar jugador");
            System.out.println("3. Mostrar equipo en orden inverso");
            System.out.println("4. Calcular porcentaje de equipo completo");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    int addPosition = pedirPosicion();
                    System.out.print("Nombre del jugador: ");
                    String nombre = scanner.nextLine();
                    anadirJugador(equipo, addPosition, nombre);
                    break;
                case 2:
                    int deletePosition = pedirPosicion();
                    eliminarJugador(equipo, deletePosition);
                    break;
                case 3:
                    mostrarInverso(equipo);
                    break;
                case 4:
                    //calcularPorcentaje(equipo);
                    break;
                case 5:
                    System.out.println("Saliendo del programa");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 5);
    }

    private static int pedirPosicion() {
        int pos;
        do {
            System.out.print("Posición (1-5): ");
            pos = scanner.nextInt();
            scanner.nextLine();
            if (pos < 1 || pos > 5) {
                System.out.println("Posición no válida");
            }
        } while (pos < 1 || pos > 5);
        return pos;
    }

    private static boolean anadirJugador(ArrayList<String> equipo, int pos, String nombre) {
        if (!posicionLibre(equipo, pos)) {
            System.out.println("La posición " + pos + " ya está ocupada");
            return false;
        }
        equipo.remove(pos - 1);
        equipo.add(pos - 1, nombre);
        System.out.println("Jugador " + nombre + " añadido en la posición " + pos);
        return true;
    }

    private static boolean eliminarJugador(ArrayList<String> equipo, int pos) {
        if (posicionLibre(equipo, pos)) {
            System.out.println("La posición " + pos + " ya estaba libre");
            return false;
        }
        equipo.remove(pos - 1);
        equipo.add(pos - 1, "");
        System.out.println("Jugador eliminado. La posición " + pos + " ahora está libre");
        return true;
    }

    private static void mostrarInverso(ArrayList<String> equipo) {
        String resultado = "";
        for (int i = equipo.size() - 1; i >= 0; i--) {
            if (!equipo.get(i).isEmpty()) {
                if (!resultado.isEmpty()) {
                    resultado = resultado + ", ";
                }
                resultado = resultado + equipo.get(i);
            }
        }
        System.out.println("Equipo: " + resultado);
    }

  
    private static boolean posicionLibre(ArrayList<String> equipo, int pos) {
        return equipo.get(pos - 1).isEmpty();
    }
}
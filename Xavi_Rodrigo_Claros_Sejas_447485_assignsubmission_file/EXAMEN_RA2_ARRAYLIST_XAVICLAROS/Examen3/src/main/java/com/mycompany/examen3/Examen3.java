/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.examen3;

import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author xavic
 */
public class Examen3 {

    public static void main(String[] args) {
        ArrayList<String> Equipo = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            Equipo.add("");
        }
        int opc;
        do {
            opc = menuEquipo();
            switch (opc) {
                case 1:
                    if (AñadirJugador(Equipo)) {
                        System.out.println("El jugador fue añadido con exito!!");
                    } else {
                        System.out.println("El jugador no puedo ser añadido");
                    }
                    break;
                case 2:
                    if (EliminarJugador(Equipo)) {
                        System.out.println("Jugador eliminado con exito!!");
                    }
                    ;
                    break;
                case 3:
                    MostrarOrdenInverso(Equipo);
                    break;
                case 4:
                    double total = CalcularPorcentaje(Equipo);
                    System.out.println("El equipo esta completo al " + total + "%");
                    break;
                case 5:
                    Salir(Equipo);
                    break;
                default:
                    System.out.println("Opcion no valida. Escoge entre 1 y 5.");
                    break;
            }

        } while (opc != 5);
    }

    public static boolean AñadirJugador(ArrayList<String> Equipo) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese nombre jugador: ");
        String jugador = scanner.nextLine();
        System.out.println("Ingrese posicion (1-5): ");
        int posicion = scanner.nextInt();
        int trueposicion = posicion - 1;
        boolean ocupado = false;
        if (!Equipo.get(trueposicion).equals("")) {
            System.out.println("La posicion " + posicion + " ya esta ocupada");
            ocupado = false;
        } else {
            Equipo.set(trueposicion, jugador);
            System.out.println("Jugador " + jugador + " añadido en la posicion " + posicion);
            ocupado = true;
        }
        return ocupado;
    }

    public static boolean EliminarJugador(ArrayList<String> Equipo) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese posicion (1-5)");
        int posicion = scanner.nextInt();
        int trueposicion = posicion - 1;
        boolean ocupado = false;
        if (Equipo.get(trueposicion).equals("")) {
            System.out.println("La posicion " + posicion + " ya estaba libre");
            ocupado = false;
        } else {
            Equipo.set(trueposicion, "");
            System.out.println("Jugador eliminado. La posicion " + posicion + " ahora esta libre");
            ocupado = true;
        }
        return ocupado;
    }

    public static void MostrarOrdenInverso(ArrayList<String> Equipo) {
        System.out.print("Equipo: ");
        for (int i = 4; i >= 0; i--) {
            if (!Equipo.get(i).equals("")) {
                System.out.print(Equipo.get(i));
            }
            if (!Equipo.get(i).equals("")) {
                System.out.print(", ");
            }

        }
    }

    public static double CalcularPorcentaje(ArrayList<String> Equipo) {
        double sum = 0;
        int jugadores = 0;
        for (int i = 0; i < Equipo.size(); i++) {
            if (!Equipo.get(i).equals("")) {
                jugadores++;

            }
        }
        sum = sum + (jugadores);
        double operacion = (sum) / 5 * 100;
        return operacion;
    }

    public static void Salir(ArrayList<String> Equipo) {
        System.out.println("Adios!!");
    }

    public static int menuEquipo() {
        Scanner scanner = new Scanner(System.in);
        int op;
        System.out.println("\nEQUIPO BALONCESTO STUCOM");
        System.out.println("------------------------");
        System.out.println("OPCION 1: AÑADIR JUGADOR");
        System.out.println("OPCION 2: ELIMINAR JUGADOR");
        System.out.println("OPCION 3: MOSTRAR ORDEN INVERSO");
        System.out.println("OPCION 4: CALCULAR PORCENTAJE");
        System.out.println("OPCION 5: SALIR");
        System.out.println("-------------------------");
        do {
            System.out.println("ESCOGE UNA OPCION (1-5): ");
            op = scanner.nextInt();
            if (op < 1 || op > 5) {
                System.out.println("Opcion no valida. Escoge entre 1 y 5.");
            }
        } while (op < 1 || op > 5);
        return op;
    }
}

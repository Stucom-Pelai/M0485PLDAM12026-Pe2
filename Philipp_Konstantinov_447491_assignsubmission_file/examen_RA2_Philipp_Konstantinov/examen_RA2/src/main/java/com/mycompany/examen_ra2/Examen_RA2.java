/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.examen_ra2;

import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author andro
 */
public class Examen_RA2 {

    public static void main(String[] args) {
        ArrayList<String> team = new ArrayList<>();
        boolean running = true;
        int opc;
        for (int i = 0; i < 5; i++) {
            team.add("");
        }
        do {
            opc = menu();
            switch (opc) {
                case 1:
                    addPlayer(team);
                    break;
                case 2:
                    removePlayer(team);
                    break;
                case 3:
                    showReverseTeam(team);
                    break;
                case 4:
                    showPercent(team);
                    break;
                case 5:
                    team.clear();
                    running = false;
                    break;
            }
        } while (running);
        System.out.println("Cerrando la aplicacion...");
    }

    public static int menu() {
        Scanner s = new Scanner(System.in);
        String LINES = "-----------------------------------------";
        int input;
        System.out.println();
        System.out.println(LINES);
        System.out.println("     Gestor del equipo de baloncesto");
        System.out.println(LINES);
        System.out.println("1. Anadir jugador");
        System.out.println("2. Eliminar jugador");
        System.out.println("3. Mostrar equipo en orden inverso");
        System.out.println("4. Calcular porcentaje del equipo completo");
        System.out.println("5. Salir");
        System.out.println(LINES);
        System.out.println("Introduzca un valor del menu:");
        input = s.nextInt();
        return input;
    }

    public static boolean addPlayer(ArrayList<String> array) {
        String LINES = "-----------------------------------------";
        System.out.println(LINES);
        boolean returnValue;
        int posicion = inputPosition();
        int arrayPosicion = posicion - 1;
        String nombre = inputName();
        if (("").equals(array.get(arrayPosicion))) {
            System.out.printf("Jugador %s anadido a la posicion %d\n", nombre, posicion);
            array.set(arrayPosicion, nombre);
            returnValue = true;
            return returnValue;
        } else {
            System.out.printf("La posicion %d ya esta ocupada\n", posicion);
            returnValue = false;
            return returnValue;
        }
    }

    public static boolean removePlayer(ArrayList<String> array) {
        String LINES = "-----------------------------------------";
        System.out.println(LINES);
        boolean returnValue;
        int posicion = inputPosition();
        int arrayPosicion = posicion - 1;
        if (!("").equals(array.get(arrayPosicion))) {
            System.out.printf("Jugador eliminado. La posicion %d ahora esta libre.\n", posicion);
            array.set(arrayPosicion, "");
            returnValue = true;
            return returnValue;
        } else {
            System.out.printf("La posicion %d ya estaba libre\n", posicion);
            returnValue = false;
            return returnValue;
        }
    }

    public static void showReverseTeam(ArrayList<String> array) {
        String LINES = "-----------------------------------------";
        System.out.println(LINES);
        boolean empty = true;
        int lastPos = 0;

        for (int i = array.size() - 1; i >= 0; i--) {
            if (!("").equals(array.get(i))) {
                empty = false;
                lastPos = i;
            }
        }

        if (empty) {
            System.out.println("El equipo no tiene jugadores!");
        } else {
            System.out.print("Equipo: ");
            for (int i = array.size() - 1; i >= 0; i--) {
                if (i == lastPos) {
                    System.out.println(array.get(i));
                } else if (!("").equals(array.get(i))) {
                    System.out.print(array.get(i) + ", ");
                }
            }
        }
    }

    public static void showPercent(ArrayList<String> array) {
        String LINES = "-----------------------------------------";
        System.out.println(LINES);
        int counter = 0;
        double percent;
        for (int i = 0; i < array.size(); i++) {
            if (!("").equals(array.get(i))) {
                counter++;
            }
        }
        percent = (counter/5.00) * 100;
        System.out.printf("El equipo esta completo al %.1f%%\n", percent);
    }

    public static int inputPosition() {
        Scanner s = new Scanner(System.in);
        int input;
        do {
            System.out.println("Introduzca una posicion para modificar:");
            input = s.nextInt();
            s.nextLine();
        } while (input < 1 || input > 5);
        return input;
    }

    public static String inputName() {
        Scanner s = new Scanner(System.in);
        String input;
        do {
            System.out.println("Introduzca un nombre para anadir:");
            input = s.nextLine();
        } while (input.isBlank());
        return input;
    }
}

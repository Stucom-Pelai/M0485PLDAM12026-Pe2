/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenarraylist;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Hugo
 */
public class ExamenRA2 {

    /**
     * @param args the command line arguments
     */
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<String> equipo = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            equipo.add("");

        }
        int opc;

        do {
            opc = menu();
            switch (opc) {
                case 1:
                    add(equipo);
                    break;
                case 2:
                    delete(equipo);
                    break;
                case 3:
                    showinvreso(equipo);
                    break;
                case 4:
                    porcentaje(equipo);
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opc != 5);
    }

    public static void add(ArrayList<String> equipo) {
        System.out.print("Elije un nombred de un jugador: ");
        String jugador = scanner.nextLine();

        if (jugador.isEmpty()) {
            System.out.println("El nombre no puede estar vacio.");
            return;
        }
        if (equipo.contains(jugador)) {
            System.out.println("El jugador " + jugador + " ya existe en el equipo.");
            return;
        }

        equipo.add(jugador);
        System.out.println("Jugador " + jugador + " added");
    }

    public static void delete(ArrayList<String> equipo) {
        System.out.print("Escribe el nombre del jugafdor para eliminar: ");
        String juagador = scanner.nextLine();

        if (equipo.remove(juagador)) {
            System.out.println("Deleting " + juagador + "...");
        } else {
            System.out.println("Ese jugador no existe en el equipo.");
        }
    }

    public static void showinvreso(ArrayList<String> equipo) {
        for (int i = equipo.size(); i < 0; i--) {
            equipo.get(i);

        }
    }

    public static void porcentaje(ArrayList<String> equipo) {
        double contador = 0;
        String prueba = "";
        for (int i = 0; i < equipo.size(); i++) {
            if (equipo.get(i) == prueba) {

            } else {
                contador++;
            }
        }
        double resultado = (contador * 100) / equipo.size();
        System.out.println("El porcentaje del equipo es de: " + resultado + "%");
    }

    public static int menu() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1) Añadir Jugador");
        System.out.println("2) Eliminar Jugador");
        System.out.println("3) Mostrar Equipo en orden inverso");
        System.out.println("4) Calcular Porcentaje del equipo");
        System.out.println("5) Salir");

        int decision = scanner.nextInt();
        scanner.nextLine();
        return decision;

    }
}

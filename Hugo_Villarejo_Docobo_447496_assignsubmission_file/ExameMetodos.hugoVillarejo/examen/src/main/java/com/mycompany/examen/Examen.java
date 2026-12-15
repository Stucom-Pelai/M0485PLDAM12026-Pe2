/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.examen;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author hugov
 */
public class Examen {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> jugador = new ArrayList<>();
    static boolean valido;

    public static void main(String[] args) {
        String nombre;
        int posicion;
        int opc;
        for (int i = 0; i < 5; i++) {
            jugador.add("");
        }
        do {

            opc = menu(jugador);

            switch (opc) {

                case 1:

                    System.out.println("Introduce el nombre:");
                    nombre = scanner.nextLine();
                    nombre = scanner.nextLine();
                    System.out.println("Introduce Posicion:");
                    posicion = scanner.nextInt();

                    añadir(jugador, posicion, nombre);
                    break;

                case 2:

                    System.out.println("Introduce Posicion:");
                    posicion = scanner.nextInt();
                    eliminar(jugador, posicion);
                    break;

                case 3:
                    mostrar(jugador);
                    break;

                case 4:
                    percent(jugador);
                    break;

                case 5:
                  jugador.clear();
                    break;
            }

        } while (opc != 5);

    }

    public static int menu(ArrayList<String> jugador) {

        System.out.println("1-Agregar jugador");
        System.out.println("2-Eliminar jugador");
        System.out.println("3-Mostrar el equipo en ordren inverso");
        System.out.println("4-Calcular porcentaje del equipo");
        System.out.println("5-Salir");

        return scanner.nextInt();

    }

    public static boolean añadir(ArrayList<String> jugador, int posicion, String nombre) {

        if (!jugador.get(posicion - 1).equals("")) {
            System.out.println("Posicion ya ocupada");
            valido = false;
        } else {
            
            jugador.set(posicion - 1, nombre);
            valido = true;
            System.out.println("Jugador " + nombre + " añadido a la posicion " + (posicion));
        }

        return valido;
    }

    public static boolean eliminar(ArrayList<String> jugador, int posicion) {

        if (!jugador.get(posicion - 1).equalsIgnoreCase("")) {
            jugador.set(posicion-1,"");
            System.out.println("Posicion "+posicion+" liberada");
            valido = true;
        } else {
            System.out.println("La posicion " + posicion + " ya esta libre");
            valido = false;
        }
        return valido;
    }
    public static void mostrar(ArrayList<String> jugador){
        for (int i = 4; i >-1; i--) {
            if (!jugador.get(i).equalsIgnoreCase("")) {
                System.out.print(jugador.get(i)+",");
               
            
            }
         
        }
      System.out.println("");
    
    }
    public static double percent(ArrayList<String> jugador){
    double contador=0;
        for (int i = 0; i < jugador.size(); i++) {
           if (!jugador.get(i).equalsIgnoreCase("")) {
               ++contador;
               
            
            }
            
        }
        double respuesta=(contador/5)*100;
                System.out.println("El quipo esta completo al "+respuesta+"%");
        return respuesta;
    }
}

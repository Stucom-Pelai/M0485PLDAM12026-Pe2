/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.examenra2_metodos_ainhoa_garcia_aliaga;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ainhoa
 */
public class ExamenRA2_Metodos_Ainhoa_Garcia_Aliaga {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opc;
        ArrayList<String> lista = new ArrayList<>();

        do {
            System.out.println("BIENVENIDO AL MENU");
            System.out.println("------------------------------------------------");
            System.out.println("1. Añadir jugador");
            System.out.println("2. Eliminar jugador");
            System.out.println("3. Mostrar el equipo en orden iverso");
            System.out.println("4. Calcular porcentaje de equipo completo");
            System.out.println("5. Salir del menú");
            System.out.println("------------------------------------------------");
            opc = scanner.nextInt();

            switch (opc) {
                case 1:
                    añadirJugador(lista);
                    break;

                case 2:
                    eliminarJugador(lista);
                    break;

                case 3:
                    mostrarEquipoOrdenInverso(lista);
                    break;

                case 4:
                    calcularPorcentajeEquipo(lista);
                    break;

                case 5:
                    salirMenu(lista);
                    break;
            }
        } while (opc != 5);
    }

    private static boolean añadirJugador(ArrayList<String> lista) {
        Scanner scanner = new Scanner(System.in);
        String nombre;
        boolean añadido;
        int posicion;
        do{
            System.out.println("Introduzca la posicion:");
            posicion = scanner.nextInt()-1;
            
            if(!lista.get(posicion).equals("nombre")){
             System.out.println("La posicion "+posicion+" ya esta ocupada.");   
             añadido = false;
            return añadido;
        }
            System.out.println("Introduzca el nombre del jugador:");
            nombre = scanner.nextLine();
            if(lista.contains(nombre)){
                System.out.println("Jugador añadido en la posicion "+posicion);
            añadido = false;
            return añadido;
        }
        }while(lista.contains(nombre));
        lista.add(posicion, nombre);
        añadido=true;
        return añadido;
        }
 


    private static void eliminarJugador(ArrayList<String> lista) {
        Scanner scanner = new Scanner(System.in);
        int posicion;
        do {
            System.out.println("Escriba la posicion:");
            posicion = scanner.nextInt() - 1;
            scanner.nextLine();
            if (posicion < 1) {
                System.out.println("Posicion invalidad");
            }
        } while (posicion < 1);

        if (posicion <= lista.size()) {
            lista.remove(posicion);
            System.out.println("Jugador eliminado. La posición " + posicion + " ahora esta libre");
        } else {
            System.out.println("La posicion " + posicion + " ya estaba libre");
        }
    }

    private static void mostrarEquipoOrdenInverso(ArrayList<String> lista) {
      String nombre;
      if (lista.get(lista.size)) -1 {
        System.out.println(nombre+",");

       }  
       }    
  

    private static void calcularPorcentajeEquipo(ArrayList<String> lista) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void salirMenu(ArrayList<String> lista) {
        System.out.println("Hasta otro momento!");
    }

}

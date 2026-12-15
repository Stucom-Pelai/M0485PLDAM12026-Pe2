/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.examenpr2metodes_miaborrello;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author miabo
 */
public class ExamenPr2Metodes_MiaBorrello {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option;
        ArrayList<String> equipos= new ArrayList<>();
        for (int i=0;i<5;i++){
            equipos.add(null);
        }
        do {
            System.out.println();
            System.out.println("--------------------------------");
            System.out.println("1. Añadir jugador");
            System.out.println("2. Eliminar jugador");
            System.out.println("3. Mostrar el equipo");
            System.out.println("4. Mostrar porcentaje");
            System.out.println("5. Salir");
            System.out.println("--------------------------------");
            System.out.print("Ingrese su opcion: ");
            option = scanner.nextInt();
            
            switch(option){
                case 1:
                    if(añadirJugador(equipos)){
                        System.out.println("El jugador se ha guardado correctamente"); 
                    }
                    break;
                case 2:
                    if(eliminarJugador(equipos)){
                        System.out.println("Jugador eliminado correctamente");
                    }
                    break;
                case 3:
                    mostrarEquipo(equipos);
                    break;
                case 4:
                    mostrarPorcentaje(equipos);
                    break;
                case 5:
                    Salir(equipos);
                    break;
            }
            
            
        }while(option !=5);
    }

    private static boolean añadirJugador(ArrayList<String> equipos) {
        Scanner scanner = new Scanner(System.in);
        String nombre;
        int posicion;
        do {
            System.out.println("Ingrese el nombre del jugador:");
            nombre = scanner.nextLine();
            if (equipos.contains(nombre)) {
                System.out.println("Error. El jugador ya esta registrado.");
                return false;
            }
        } while (equipos.contains(nombre));
       
        do{
            System.out.println("Ingrese la posicion en la que desea guardar:");
            posicion=scanner.nextInt() -1;
            if(equipos.get(posicion) != null){
                System.out.println("Error. La posicion ya esta ocupada.");
                return false;    
            }
        }while(equipos.get(posicion)!= null);
        
        equipos.add(posicion, nombre);
        return true;
       
   }

    private static boolean eliminarJugador(ArrayList<String> equipos) {
        Scanner scanner = new Scanner(System.in);
        int posicion;
        do {
            System.out.println("Ingrese la posicion en la que desea eliminar:");
            posicion = scanner.nextInt() - 1;
            scanner.nextLine();
            if (posicion < 0) {
                System.out.println("Invalid position");
                return false;
            }
        } while (posicion < 0);
        
        equipos.set(posicion, null);
        return true;
    }

    private static void mostrarEquipo(ArrayList<String> equipos) {
        for (int i = equipos.size()-1; i >= 0 ; i--) {
            if(equipos.get(i)!=null){
                System.out.print(equipos.get(i)+", ");
            }
        }
    }

    private static void mostrarPorcentaje(ArrayList<String> equipos) {
        int cont=0;
        double porcentaje;
        for(int i=0;i<equipos.size();i++){
           if(equipos.get(i)!=null){
               cont++;
           } 
        }
        porcentaje=(cont*100)/equipos.size();
        System.out.println("El equipo está completo al "+porcentaje+"%");
            
    }

    private static void Salir(ArrayList<String> equipos) {
        equipos.clear();
        System.out.println("Vuelve pronto!");
    }
}

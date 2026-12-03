/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ra2_examen;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author auristar
 */
public class RA2_Examen {

    public static void main(String[] args) {
        
        ArrayList<String> equipo = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        iniciar(equipo);
        boolean exit = false;
        
        do {          
            switch (menu(equipo, sc)) {
                case 1:
                    jugadorAdd(equipo,sc);
                    break;
                case 2:
                    jugadorRemove(equipo,sc);
                    break;
                case 3:
                    equipoShow(equipo);
                    break;
                case 4:
                    equipoPercentage(equipo);
                    break;
                case 5:
                    System.out.println("Saliendo del menú");
                    exit=true;
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
            
        } while (!exit);
    }
    
    
    public static void iniciar (ArrayList<String> equipo) {
        for (int i=0; i <5; i++) {
            equipo.add("");
        }
    }
    public static int menu (ArrayList<String> equipo, Scanner sc) {
        
        System.out.println("------Baloncesto------");
        System.out.println("1.- Añadir jugador");
        System.out.println("2.- Eliminar jugador");
        System.out.println("3.- Mostrar el equipo en orden inverso");
        System.out.println("4.- Calcular porcentaje de equipo completo");
        System.out.println("5.- Salir del menu");
        System.out.println("Elige una opción 1-5");
        int opc = sc.nextInt();
        
        return opc;
    }
    public static boolean jugadorAdd(ArrayList<String> equipo, Scanner sc) {
        boolean ocupada=false;
        boolean correcto = false;
        
        do{
            
        System.out.println("Por favor introduce la posición(1-5)");
        int position = sc.nextInt();
        if(position>=1 && position <=5) {
        sc.nextLine();
        if(equipo.get(position-1).equals("")) {
            System.out.println("Introduce el nombre");
            String name = sc.nextLine();
            equipo.set(position-1, name);
            System.out.println("Jugador "+name+" añadido a la posición "+position);
            ocupada=true;
        }
        else {
            System.out.println("La posición ya está ocupada");
            ocupada=false;
                }
        correcto=true;
        } else {
            System.out.println("Posición no válida. Introduce otra opción.");
            correcto=false;
                }
        
        } while(!correcto);
        return ocupada;
    }
    public static boolean jugadorRemove(ArrayList<String> equipo, Scanner sc) {
        boolean eliminar = false;
        boolean correcto = false;
        
        do {
            
        System.out.println("Introduce una posición (1-5):");
        int position = sc.nextInt();
        if(position>=1 && position <=5) {
            if(!equipo.get(position-1).equals("")) {
            equipo.set(position, "");
            System.out.println("Jugador eliminado. La posición "+position+" ahora está libre.");
            eliminar=true;
        }
            else {
                    System.out.println("La posición ya estaba libre");
                    eliminar=false;
                    }
            correcto = true;
        } else {
            System.out.println("Posición no válida. Introduce otra opción.");
            correcto=false;
        }
        
        } while(!correcto);
        
        return eliminar;
    }
    public static void equipoShow (ArrayList<String> equipo) {
        
        for (int i=equipo.size(); i>0; i--) {
            if(!equipo.get(i-1).equals(""))  {
            System.out.print(equipo.get(i-1)+", ");
            }
        }
        System.out.println();
        }
    public static void equipoPercentage (ArrayList<String> equipo)  {
            double ocupadaSum = 0;
            
            for(int i=0; i<equipo.size();i++) {
                if(!equipo.get(i).equals("")) {
                    ocupadaSum++;
                }
            }
            double percentage = ocupadaSum/equipo.size() * 100;
            System.out.println("El equipo está completo al " + percentage+"%");
        }
    
    
}

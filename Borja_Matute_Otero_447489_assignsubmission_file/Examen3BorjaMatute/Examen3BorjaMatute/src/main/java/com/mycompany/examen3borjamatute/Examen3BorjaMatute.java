/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.examen3borjamatute;

import static com.mycompany.examen3borjamatute.Examen3BorjaMatute.position;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author kibmo
 */
public class Examen3BorjaMatute {

    public static void main(String[] args) {
        ArrayList<String> equipo = new ArrayList<>();
        final int MAX_POSICIONES=5; 
        int opcion;
        int position;
        String name;
        for (int i = 0; i < MAX_POSICIONES; i++) {
            equipo.add("");
        }
        do{
            opcion = menu(equipo);
        switch (opcion) {
            case 1:
                position=position(equipo);
                name=name(equipo);
                if (addPlayer(equipo, position, name)) {
                    System.out.println("Se pudo añadir al jugador");
                }
                else{System.out.println("No se pudo añadir al jugador");}
                break;
            case 2:
                position=position(equipo);
                if (removePlayer(equipo, position)) {
                    System.out.println("Se pudo eliminar al jugador");
                }
                else{System.out.println("No se pudo eliminar al jugador");}
                break;
            case 3:
                showTeamReverse(equipo);
                break;
            case 4:
                percentage(equipo);
                break;
            case 5:
                System.out.println("Cerrando programa...");
                break;
            default:
                System.out.println("Introduzca una opcion valida (1-5)");
        }
        } while (opcion!=5);
                       
    }

    public static int menu(ArrayList<String> equipo) {
        Scanner sc=new Scanner(System.in);
        System.out.println("---------------");
        System.out.println("1). Poner Jugador");
        System.out.println("2). Eliminar jugador");
        System.out.println("3). Mostrar equipo en orden inverso");
        System.out.println("4). Calcular porcentaje del equipo completo");
        System.out.println("5). Salir");
        System.out.println("---------------");
        System.out.println("Introduzca opcion");
        int opcion = sc.nextInt();
        return opcion;
    }
    
    public static int position(ArrayList<String> equipo) {
        Scanner sc=new Scanner(System.in);
        int posicion;
        System.out.println("Introduzca posicion:");
        posicion=sc.nextInt();
        return posicion;
    }
    public static String name(ArrayList<String> equipo) {
        Scanner sc=new Scanner(System.in);
        String nombre;
        System.out.println("Introduzca nombre:");
        nombre=sc.nextLine();
        return nombre;
    }

    public static boolean addPlayer(ArrayList<String> equipo,int position,String name) {
        boolean añadido = false;
        if (equipo.get(position-1).equals("")) {
            equipo.set(position-1, name);
            System.out.println("Jugador "+name+" añadido en la posicion "+position);
            añadido=true;
        }else{
            System.out.println("La posicion "+position+" ya esta ocupada");
            añadido= false;
        }
        return añadido;
    }
    
    public static boolean removePlayer(ArrayList<String> equipo, int position) {
        boolean eliminar=false;
        if (!equipo.get(position-1).equalsIgnoreCase("")) {
            equipo.set(position-1, "");
            System.out.println("Jugador eliminado. La posicion "+position+" ahora esta libre");
            eliminar=true;
            
        }else{
            System.out.println("La posicion "+position+" ya estaba libre");
            eliminar=false;
        }
        return eliminar;
    }

    public static void showTeamReverse(ArrayList<String> equipo) {
        System.out.println("Equipo: ");
        for (int i = 0; i <= equipo.size(); i--) {
            if (equipo.get(i).equals("")) {
          
            }else{System.out.println(equipo.get(i)+", ");}
        }
    }

    public static double percentage(ArrayList<String> equipo) {
        double counter=0.0;
        int sum;
        for (int i = 0; i < equipo.size(); i++) {
            if (!equipo.get(i).equalsIgnoreCase("")) {
                counter++;
            }    
        }
        double mult=counter*100.0;
        double average=mult/5;
        System.out.println("El equipo esta al completo al "+average+"%");
        return average;
            
    }
}


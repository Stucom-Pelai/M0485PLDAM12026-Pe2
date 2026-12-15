/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.ra2_examen_jose_a_martinez;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author joser
 */
public class RA2_Examen_Jose_A_Martinez {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> baloncesto = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            baloncesto.add("");
        }
        int opcion;
        int posicion_user;
        String jugador = "";

        do {
            opcion = menu();

            switch (opcion) {
                case 1:
                    System.out.println("Dime una posicion del 1 al 5");
                    posicion_user = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Dime el nombre del jugador.");
                    
                    jugador = scanner.nextLine();
                    añadirJugador(baloncesto, posicion_user, jugador);
                    break;
                case 2:
                    System.out.println("Dime una posicion del 1 al 5");
                    posicion_user = scanner.nextInt();
                    eliminarJugador(baloncesto, posicion_user);
                    break;
                case 3:
                    mostrarEquipoInverso(baloncesto);
                    break;
                case 4:
                    calcularPorcentaje(baloncesto);
                    break;
                case 5:
                    Salir(baloncesto);
                    break;
            }
        } while (opcion != 5);
    }

    public static int menu() {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        String lineas = "------------------------------------";

        System.out.println("------------[BALONCESTO]---------------");
        System.out.println("1. Añadir jugador");
        System.out.println("2. Eliminar jugador");
        System.out.println("3. Mostrar el equipo en orden inverso");
        System.out.println("4. Calcular porcentaje de equipo completo");
        System.out.println("5. Salir del menu");

        System.out.println(lineas);

        opcion = scanner.nextInt();
        return opcion;
    }

    public static boolean añadirJugador(ArrayList<String> baloncesto, int posicion_user, String jugador) {

        boolean ocupada = false;

        if (baloncesto.get(posicion_user - 1).equalsIgnoreCase("")) {
            baloncesto.set(posicion_user - 1, jugador);
            ocupada = true;
            System.out.println("Jugador " + jugador + " añadido en la posicion " + posicion_user);
            
        } else {
            ocupada = false;
            System.out.println("La posicion " + posicion_user + " ya esta ocupada");
        }
        return ocupada;
    }

    public static boolean eliminarJugador(ArrayList<String> baloncesto, int posicion_user) {
        Scanner scanner = new Scanner(System.in);
        
        boolean existe = false;
        
      do{  
        if(posicion_user < 1 || posicion_user > 4){
            System.out.println("Solo puede introducir una poscion del 1 al 5. Pon otro numero");
            existe = false;
            return existe;
        }
       
        
           else if (baloncesto.get(posicion_user).equals("")){
               System.out.println("La posicion " + (posicion_user+1) + "ya estaba libre");
               existe = false;
               return existe;
           }
    }while(baloncesto.get(posicion_user).equals("") || (posicion_user <0 || posicion_user > 4));
    baloncesto.set(posicion_user, "");
    existe=true;
    System.out.println("Jugador eliminado. La posicion " + (posicion_user+1) + " ahora esta libre ");
    return existe;
    }
    public static void mostrarEquipoInverso(ArrayList<String> baloncesto) {
        boolean primero = true;
        System.out.print("Equipo: ");
        for(int i = baloncesto.size()-1; i > -1; i--){
            if(!baloncesto.get(i).equals("")){
                if(!primero){
                    System.out.print(", ");
                }
            }
            System.out.print(baloncesto.get(i));
            primero = false;
        }
System.out.println();
    }

    public static void calcularPorcentaje(ArrayList<String> baloncesto) {
        double ocupado = 0.0;
        for(int i = 0; i < baloncesto.size(); i++){
            if(!baloncesto.get(i).equals("")){
                ocupado++;
            }
        }
        double porcentaje = ocupado/5.0*100.0;
        System.out.println("El equipo esta completo al " + porcentaje + "%");

    }

    public static void Salir(ArrayList<String> baloncesto) {
        baloncesto.clear();
        System.out.println("Vaciando programa.. Finalizando programa");

    }

}

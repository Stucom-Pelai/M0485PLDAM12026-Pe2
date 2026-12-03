/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.examenra2;

import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author jarqu
 */
public class ExamenRA2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<String> equipo = new ArrayList<>();
        final int MAX_POSICIONES = 5;
        int opcion;
        String jugador = "";
        int posicion = 0;
        
        for(int i = 0; i < MAX_POSICIONES; i++){
            equipo.add("");
        }
        
        do {
            opcion = menu();
            switch (opcion) {
                case 1:
                    boolean añadido = false;
                    jugador = askJugador();
                    posicion = askPosicion(equipo);
                    añadido = addJugador(equipo, jugador, posicion);
                    System.out.println("Añadido: " + añadido);
                    break;
                case 2:
                    boolean eliminado = false;
                    posicion = askPosicion(equipo);
                    eliminado = eliminarJugador(equipo, posicion);
                    System.out.println("Eliminado: " + eliminado);
                    break;
                case 3:
                    mostrar(equipo);
                    break;
                case 4:
                    porcentaje(equipo);
                    break;
                case 5:
                    salir(equipo);
                    break;
                default:
                    System.out.println("Elija una opcion valida (1-5)");
                    break;
            }
        } while (opcion != 5);
    }

    public static int menu() {

        Scanner scan = new Scanner(System.in);
        int opcion = 0;
        System.out.println();
        System.out.println("--------------------------------");
        System.out.println("1. Añadir jugador.");
        System.out.println("2. Eliminar jugador.");
        System.out.println("3. Mostrar equipo.");
        System.out.println("4. Porcentaje equipo.");
        System.out.println("5. Salir.");
        System.out.println("--------------------------------");
        System.out.println("Introduce una opcion (1-5): ");
        opcion = scan.nextInt();
        return opcion;
    }
    
    public static String askJugador(){
        
        Scanner scan = new Scanner(System.in);
        boolean nombreCorrecto = false;
        String jugador = "";
        System.out.println("Introduce el nombre del jugador:");
        jugador = scan.nextLine();
        
        return jugador;
    }
            
    public static int askPosicion(ArrayList<String> equipo){
        
        Scanner scan = new Scanner(System.in);
        int posicion = 0;
        boolean rangoInvalido = false;
        do{
            System.out.println("Introduce la posicion:");
            posicion = scan.nextInt();
            if(posicion < 1 || posicion > equipo.size()){
                System.out.println("La posicioin esta fuera del rango!");
                rangoInvalido = true;
            }else{
                rangoInvalido = false;
            }
        }while(rangoInvalido);
        
        return posicion;
    }        
    
    public static boolean addJugador(ArrayList<String> equipo, String jugador, int posicion){
        
        boolean añadido = false;
        if(equipo.get(posicion - 1).equalsIgnoreCase("")){
            equipo.set(posicion - 1, jugador);
            añadido = true;
            System.out.println("El jugador " + jugador + " se a añadido en la posicion " + posicion);
        }else{
            añadido = false;
            System.out.println("La posicion " + posicion + " ya estaba ocupada");
        }
        return añadido;
    }
    
    public static boolean eliminarJugador(ArrayList<String> equipo, int posicion){
        
        boolean eliminado = false;
        
        if(!equipo.get(posicion - 1).equalsIgnoreCase("")){
            equipo.set(posicion - 1, "");
            eliminado = true;
            System.out.println("Jugador eliminado. La posicion " + posicion + " ahora esta  libre");
        }else{
            System.out.println("La posicion " + posicion + " ya estaba libre");
        }
        return eliminado;
    }
    
    public static void mostrar(ArrayList<String> equipo){
        
        System.out.print("Equipo: ");
        for(int i = 5; i > 0; i--){
            
            if(!equipo.get(i -1).equalsIgnoreCase("")){
                System.out.print(equipo.get(i -1) + ", ");
            }
            
        }
    }
    
    public static void porcentaje(ArrayList<String> equipo){
        
        int counter = 0;
        int maximoJugadores = 5;
        double resultado = 0;
        for(int i = 0; i < equipo.size(); i++){
            if(!equipo.get(i).equalsIgnoreCase("")){
                counter++;
            }
        }
        
        resultado =(double) counter / maximoJugadores * 100;
        System.out.println("El equipo esta completo al " + resultado + "%");
        
    }
    
    public static void salir(ArrayList<String> equipo){
        
        equipo.clear();
        System.out.println("Limpiando registro...");
        System.out.println("Cerrando programa...");
    }
}

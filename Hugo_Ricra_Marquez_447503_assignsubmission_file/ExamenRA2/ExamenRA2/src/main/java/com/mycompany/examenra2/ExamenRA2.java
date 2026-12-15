package com.mycompany.examenra2;

import java.util.ArrayList;
import java.util.Scanner;

public class ExamenRA2 {

//1. INICIALIZACION DEL ARRAYLIST
    public static void main(String[] args, String jugador) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<String> Equipo = new ArrayList<>();

        int opc;

        do {
            opc = menu(entrada);

            switch (opc) {
                case 1 -> {
                    System.out.println("");
                    Scanner entrada = new Scanner(System.in);
                    System.out.print("In");
                    String equipo = entrada.nextLine();
                    boolean afegit = false;
                    for (int i = 0; i < EQUIPO.size(); i++) {
                        if (equipo.get(i) == null) {
                            equipo.set(i, jugador);
                            afegit = true;
                            System.out.println("Jugador N añadido en la posicion X" + i);
                            break;
                        }
                    }
                    if (!afegit) {
                        System.out.println("La posición X ya esta ocupada");
                    }
                }
                case 2 -> {
                    System.out.println("");
                    Scanner entrada = new Scanner(System.in);
                    System.out.print("Introduce el nombre del jugador a eliminar: ");
                    String pokemon = entrada.nextLine();
                    boolean trobat = false;
                    for (int i = 0; i < pokedex.size(); i++) {
                        String actual = pokedex.get(i);
                        if (actual != null && actual.equalsIgnoreCase(jugador)) {
                            pokedex.set(i, null);
                            trobat = true;
                            System.out.println("Jugador eliminado. La posición X ahora esta libre" + i);
                        }
                    }
                    if (!trobat) {
                        System.out.println("La posicion X ya estaba libre");
                    }
                }
                case 3 -> System.out.println("");
                
                case 4 -> System.out.println("");
                case 5 -> System.out.println("");

            }
            //1. AÑADIR JUGADOR
            //2. ELIMINAR JUGADOR
            //3. MOSTRAR EL EQUIPO EN ORDEN INVERSO
            //4.
                    }
    }

    private static int menu(Scanner entrada) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

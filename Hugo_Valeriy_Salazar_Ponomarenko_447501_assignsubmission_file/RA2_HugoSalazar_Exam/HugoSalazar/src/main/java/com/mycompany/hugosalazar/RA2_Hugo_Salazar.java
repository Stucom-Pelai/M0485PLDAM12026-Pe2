package com.mycompany.hugosalazar;

import java.util.Scanner;

import java.util.ArrayList;

public class RA2_Hugo_Salazar {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<String> player = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            player.add("libre");
        }

        int opc;
        do {
            opc = menu();
            switch (opc) {
                case 1:
                    addPlayer(player);
                    break;

                case 2:
                    deleatPlayer(player);
                    break;

                case 3:
                    showTeamOrder(player);
                    break;

                case 4:
                    percentPlayers(player);
                    break;

                case 5:
                    System.out.println("Adios!");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        } while (opc != 5);
    }

    private static int menu() {
        System.out.println("1) Añadir jugador");
        System.out.println("2) Eliminar jugador");
        System.out.println("3) Monstrar el equipo");
        System.out.println("4) Calcular porcentaje de equipo completo");
        System.out.println("5) Salir");
        return scanner.nextInt();
    }

    private static void addPlayer(ArrayList<String> player) {
        System.out.println("Posicion (1-5):");
        int numero = scanner.nextInt();
        System.out.println("Nombre del jugador");
        String nombre = scanner.next();

        int pos = numero - 1;

        if (pos < 0 && pos >= player.size()) {
            System.out.println("Posicion ocupada");
        } else if (player.get(pos).equals("libre")) {
            player.set(pos, nombre);
            System.out.println("Jugador " + nombre + " añadido en la posicion " + numero);
        } else {
            System.out.println("La posicion " + numero + "ya esta ocupada");
        }
    }

    private static void deleatPlayer(ArrayList<String> player) {
        System.out.println("Posicion (1-5):");
        int numero = scanner.nextInt();
        
        int pos = numero - 1;
        
        if (pos < 0 && pos >= player.size()) {
            System.out.println("Esa posicion no existe");
        }
        else if (player.get(pos).equals("libre")) {
            System.out.println("La posicion" + numero + " ya esta libre");
        } 
        else {
            player.set(pos, "libre");
            System.out.println("Jugador eliminado. La posicion " + numero + " ahora esta libre");
        }
    }

    private static void showTeamOrder(ArrayList<String> player) {
        String players = "";
        for (int i = player.size() - 1; i >= 0; i--) {
            if (!player.get(i).equals("libre")) {
                if (players.length() > 0) {
                    players = players = ", ";
                }
            }
            players = players + player.get(i);
        }
    }

    private static void percentPlayers(ArrayList<String> player) {
        
    }
}

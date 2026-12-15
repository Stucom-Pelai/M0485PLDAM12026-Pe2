/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenpoo1;

import java.time.temporal.Temporal;
import java.util.ArrayList;
import java.util.Scanner;

public class ExamenPOO1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<Double> termometro = new ArrayList<>();
//        termometro.add(22.0);
//        termometro.add(25.0);
//        termometro.add(30.0);
        for (int i = 0; i < 6; i++) {
            termometro.add(0.0);
        }
        int opc;
        do {

            opc = menu();
            switch (opc) {
                case 1:
                    Scanner sc1 = new Scanner(System.in);
                    System.out.println("Escribe la posicion donde quieras registrar la temperatura(1-6): ");
                    int posicion = sc1.nextInt();
                    System.out.println("Escribe la temperatura que quieras registrar: ");
                    double temperatura = sc1.nextDouble();
                    registrarTemperatura(termometro, posicion, temperatura);
                    break;
                case 2:
                    Scanner sc2 = new Scanner(System.in);
                    System.out.println("Escribe la posicion donde quieras eliminar la temperatura(1-6): ");
                    int posicion1 = sc2.nextInt();
                    eliminarRegistroTemperatura(termometro, posicion1);
                    break;
                case 3:
                    Scanner sc3 = new Scanner(System.in);

                    System.out.println("Escribe una temperatura para contar los mas altos: ");
                    double inputTemperatura = sc3.nextDouble();
//                     sc.nextLine(); 

                    contarTemperaturaMayorInput(termometro, inputTemperatura);

                    break;
                case 4:
                    calcularTemperaturaMedia(termometro);
                    break;
                case 5:
                    salir();
                    break;
                default:
                    System.out.println("Opcion Invalida");
            }
        } while (opc != 5);
    }

    public static int menu() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("1.- Registrar temperatura");
        System.out.println("2.- Eliminar registro temperatura");
        System.out.println("3.- Contar temperaturas mas altas a un input");
        System.out.println("4.- Calcular temperatura media");
        System.out.println("0.- Salir");
        return teclado.nextInt();
    }

//    private static void registrarTemperatura(ArrayList<Double> termometro) {
//
//    }
//
//    private static void eliminarRegistroTemperatura(ArrayList<Double> termometro) {
//    }
    private static int contarTemperaturaMayorInput(ArrayList<Double> termometro, double inputTemperatura) {
        Scanner sc = new Scanner(System.in);
//        sc.nextLine();
        int count = 0;
        System.out.print("[");
        for (int i = 0; i < termometro.size(); i++) {
            Double termo = termometro.get(i);
//            if (i > termometro.size()) {
//            System.out.print(termo + ",");
//            }
            if (termo > inputTemperatura) {
                double tmp = termometro.get(i);
                for (int j = 0; j < termometro.size(); j++) {
                    System.out.print(tmp + ",");

                }
                count++;
            }
        }
        System.out.print("]");
        sc.nextLine();
        System.out.println("Existen " + count + " temperaturas mayores a " + inputTemperatura + " ºC");
        return count;

    }

    private static void salir() {
        System.out.println("saliendo...");
    }

    private static double calcularTemperaturaMedia(ArrayList<Double> termometro) {
        double temperaturaMedia = 0.0;
        double suma = 0.0;
        for (int i = 0; i < termometro.size(); i++) {
            if (termometro.get(i) > 0.0) {
                suma += termometro.get(i);

            }

        }
        temperaturaMedia = suma / termometro.size();
        System.out.println("La temperatura media es de " + temperaturaMedia + " ºC");
        return temperaturaMedia;

    }

    private static boolean registrarTemperatura(ArrayList<Double> termometro, int posicion, double temperatura) {
        if (termometro.get(posicion).equals(0.0)) {
            termometro.set(posicion, temperatura);
            System.out.println("Temperatura " + temperatura + "Cº" + "registrada en la posicion " + posicion);
            return true;

        } else {
            System.out.println("La posicion " + posicion + " ya tiene un registro");
            return false;
        }

    }

    private static boolean eliminarRegistroTemperatura(ArrayList<Double> termometro, int posicion1) {
        if (!termometro.get(posicion1).equals(0.0)) {
            termometro.set(posicion1, 0.0);
            System.out.println("Regitro eliminado. La posicion " + posicion1);
            return true;

        } else {
            System.out.println("La posicion" + posicion1 + " ya estaba libre");
            return false;
        }
    }

}

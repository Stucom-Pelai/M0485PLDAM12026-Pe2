
import java.util.ArrayList;
import java.util.Scanner;

public class Examen_RA2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<String> equipo = new ArrayList<String>(5);
        for (int i = 0; i < 5; i++) {
            equipo.add("");
        }
        int opc;
        do {
            opc = menu();
            switch (opc) {
                case 1:
                    añadirJugador(equipo, scanner);
                    break;
                case 2:
                    eliminarJugador(equipo, scanner);
                    break;
                case 3:
                    mostrarEquipoRevers(equipo);
                    break;
                case 4:
                    pocentajeDeCompleto(equipo);
                    break;
                case 5:
                    vaciar(equipo);
            }
        } while (opc != 5);
    }

    public static int menu() {
        int opc;
        Scanner scanner = new Scanner(System.in);
        System.out.println("1: Añadir Jugador");
        System.out.println("2: Eliminar Jugador");
        System.out.println("3: Mostrar Equipo Orden Inverso");
        System.out.println("4: Calcular Porcentaje De Equipo Completo");//DOUBLES
        System.out.println("5: Salir Del Menu");
        do {
            opc = scanner.nextInt();
            if (opc > 5 || opc < 0) {
                System.out.println("Opcion invalida");
            }
        } while (opc > 5 || opc < 0);

        return opc;
    }

    public static boolean añadirJugador(ArrayList<String> equipo, Scanner scanner) {
        String nombre;
        int posicion = puesto(scanner);
        if (!equipo.get(posicion - 1).equals("")) {
            System.out.println("La posicion " + posicion + " ya esta ocupada");
            return false;
        } else {
            do {
                System.out.println("Indique nombre jugador: ");
                nombre = scanner.nextLine().trim();
                if (nombre.equals("")) {
                    System.out.println("No puede estar vacio");
                }
            } while (nombre.equals(""));
            equipo.set(posicion - 1, nombre);
            System.out.println("Jugador " + nombre + " añadido en la posicion " + posicion);
            return true;
        }

    }

    public static boolean eliminarJugador(ArrayList<String> equipo, Scanner scanner) {

        int posicion = puesto(scanner);
        if (equipo.get(posicion - 1).equals("")) {
            System.out.println("La posicion " + posicion + " ya estaba libre");
            return false;
        } else {
            equipo.set(posicion - 1, "");
            System.out.println("Jugador eliminado. La posicion " + posicion + " ahora esta libre");
            return true;
        }
    }

    public static void mostrarEquipoRevers(ArrayList<String> equipo) {
        boolean vacia = true;
        System.out.print("Equipo: ");

        for (int i = 4; i >= 0; i--) {
            if (!equipo.get(i).equals("")&& i!=4) {
                System.out.print(", "+ equipo.get(i));
                vacia = false;
            } else if (i == 4) {
                System.out.print(equipo.get(i));
            }
        }

        if (vacia) {
            System.out.println("El equipo esta vacio.");
        }
        System.out.println("");
    }

    public static void pocentajeDeCompleto(ArrayList<String> equipo) {
        double count = 0;
        for (String jugador : equipo) {
            if (!jugador.equals("")) {
                count++;
            }
        }
        double porcentaje = count/equipo.size() *100.00;
        System.out.println("El equipo esta completo al " + porcentaje + "%");
    }

    public static void vaciar(ArrayList<String> equipo) {
        equipo.clear();
    }

    public static int puesto(Scanner scanner) {
        int puesto;
        do {
            System.out.print("Cual posicion? ");
            puesto = scanner.nextInt();
            scanner.nextLine();
            if (puesto < 1 || puesto > 5) {
                System.out.println("Posicion Invalida");
            }
        } while (puesto < 1 || puesto > 5);
        return puesto;
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package stucom.examenra2;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author Alex
 */
public class ExamenRA2 {

    public static int menu(ArrayList<String> equipo) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nSelecciona una opción (1-5): ");
        System.out.println("1. Añadir jugador");
        System.out.println("2. Eliminar jugador");
        System.out.println("3. Mostrar el equipo en orden inverso");
        System.out.println("4. Calcular porcentaje de equipo completo");
        System.out.println("5. Salir"); 
        return scanner.nextInt();        
    }
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> equipo = new ArrayList<>();
        boolean vacio=false;
         for (int i = 0; i < 5; i++) {
            equipo.add("");
            vacio=true;
        }
        int opc;
        int posicion;
        String nombre;
        boolean eliminar;
        boolean añadir;
        do {
            opc = menu(equipo);

            switch (opc) {
                case 1:
                    añadir=false;
                    System.out.println("Indique la posición (1-5):");
                    posicion=scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Indique el nombre del jugador:");
                    nombre=scanner.nextLine().trim();
                    AñadirJugador(equipo, posicion, nombre, añadir,vacio);
                    System.out.println("Acción realizada? "+añadir);
                    break;

                case 2:
                    eliminar=false;
                    System.out.println("Indique la posición (1-5):");
                    posicion=scanner.nextInt();
                    EliminarJugador(equipo,posicion,eliminar, vacio);
                    System.out.println("Acción realizada? "+eliminar);
                    break;

                case 3:
                    MostrarEquipoInverso(equipo);
                    break;

                case 4:
                    PorcentajeEquipo(equipo,vacio);
                    break;

                case 5:
                    System.out.println("Saliendo del programa.");
                    CerrarProg(equipo);
                    break;

                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        } while (opc != 5);}

    public static boolean AñadirJugador(ArrayList<String> equipo,int posicion,String nombre,boolean añadir, boolean vacio) {
         int a=posicion-1;
         
        if (equipo.get(a)=="") {
            equipo.set(a,nombre);
            System.out.println(nombre);
            System.out.println("Jugador "+nombre+" añadido en la posición "+posicion);
            añadir=true;
            vacio=false;

        } else {
            System.out.println("Posición ya ocupada");
            añadir=false;}
        return añadir;
    }

    public static boolean EliminarJugador(ArrayList<String> equipo, int posicion, boolean eliminar,boolean vacio) {
         int a=posicion-1; 
         for(int i=a; i<equipo.size();i++){
        if (vacio=false){
            equipo.set(a,"");
            System.out.println("Jugador eliminado."+" La posición "+posicion+" ahora está libre.");
            eliminar=true;
            break;
        } if (vacio=true){
            System.out.println("Posición ya vacía");
            eliminar=false;
        break;}
        } return eliminar;}

    public static void MostrarEquipoInverso(ArrayList<String> equipo) { 
        System.out.print("Equipo: ");
        for (int i=4;i>equipo.size();i--){
            if (equipo.get(i)=="") {
                
            } else {
                System.out.print(equipo.get(i)+", ");
            }
            }
        
    }

    public static void PorcentajeEquipo(ArrayList<String> equipo, boolean vacio) {
        int contador=0;
    for(int i=0;i<equipo.size();i++){
        if(vacio=false){
            contador++;
        }}
    double porcentaje=(contador/5)*100;
    System.out.println("El equipo está completo al "+porcentaje+"%");
    }

    public static void CerrarProg(ArrayList<String> equipo) {
    for(int i=0;i==equipo.size();i++){
        equipo.remove(i);}}

}

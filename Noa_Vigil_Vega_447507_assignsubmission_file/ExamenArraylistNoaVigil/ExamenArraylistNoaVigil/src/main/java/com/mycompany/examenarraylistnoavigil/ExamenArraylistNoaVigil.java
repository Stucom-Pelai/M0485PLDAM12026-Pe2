/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.examenarraylistnoavigil;
import java.util.ArrayList;
import java.util.Scanner;


public class ExamenArraylistNoaVigil {
public static void main(String[] args) {
    
ArrayList<String> baloncesto = new ArrayList<>();

for(int i=0; i<5;i++){
    baloncesto.add("");
}

int opcion;
do{
  opcion = menu();
    switch(opcion){
        case 1: AñadirJugador(baloncesto); 
            break;
        case 2: EliminarJugador(baloncesto); 
            break;
        case 3: OrdenInverso(baloncesto); 
            break;
        case 4: CalcularPorcentaje(baloncesto); 
            break;
        case 5: Salir(baloncesto); 
            break;
        default: System.out.println("Opcion invalida. Escoja una opcion del 1 al 5");
            
        
    }
    
}while (opcion != 5);
}


private static int menu() {
Scanner scanner = new Scanner (System.in);
        String LINES = "-------------------------------------";
        
        System.out.println(LINES);
        System.out.println("1. Añadir jugador");
        System.out.println("2. Eliminar jugador");
        System.out.println("3. Mostrar el equipo en orden inverso");        
        System.out.println("4. Calcular porcentaje de equipo completo");
        System.out.println("5. Salir");
        System.out.println(LINES);
        System.out.println("Escoja una opcion del menu");
        int opcion = scanner.nextInt();
        return opcion;   
}

//------------------------------------
//------------------------------------

private static boolean AñadirJugador(ArrayList<String> baloncesto) {
Scanner scanner = new Scanner(System.in);
String nombre;
boolean añadido;
int posicion;

do{
    System.out.println("Introduzca la posicion (1-5)");
    posicion = scanner.nextInt()-1;
    if(posicion<0 || posicion>4){
        System.out.println("Solo puede introducir una posicion del 1 al 5. Vuelva a intentarlo.");   
        añadido = false;
        return añadido;
    }
    else if(!baloncesto.get(posicion).equals("")){
        System.out.println("La posicion" + (posicion+1) +  "ya esta ocupada.");   
        añadido = false;
        return añadido;
    }
}while(!baloncesto.get(posicion).equals("") || (posicion<0 || posicion>4));


System.out.println("Introduzca el nombre del jugador");
scanner.nextLine();
nombre = scanner.nextLine();


baloncesto.add(posicion, nombre);
añadido=true;
System.out.println("Jugador "+ nombre + " añadido en la posicion " + (posicion+1));
return añadido;
}

//------------------------------------
//------------------------------------

private static boolean EliminarJugador(ArrayList<String> baloncesto) {
Scanner scanner = new Scanner(System.in);
String nombre;
boolean liberado;
int posicion;

do{
    System.out.println("Introduzca la posicion (1-5)");
    posicion = scanner.nextInt()-1;
    if(posicion<0 || posicion>4){
        System.out.println("Solo puede introducir una posicion del 1 al 5. Vuelva a intentarlo.");   
        liberado = false;
        return liberado;
    }
    else if(baloncesto.get(posicion).equals("")){
            System.out.println("La posicion" + (posicion+1) +  "ya estaba libre.");   
            liberado = false;
            return liberado;
    }
    
}while(baloncesto.get(posicion).equals("") || (posicion<0 || posicion>4));

baloncesto.set(posicion, "");
liberado=true;
System.out.println("Jugador eliminado. La posicion " + (posicion+1) + " ahora esta libre");
return liberado;
}

//------------------------------------
//------------------------------------

private static void OrdenInverso(ArrayList<String> baloncesto) {
boolean primero=true;
for(int i=baloncesto.size()-1;i>-1;i--){
    if(!baloncesto.get(i).equals("")){
        if(!primero){
            System.out.print(", ");
        }
        System.out.print(baloncesto.get(i));
        primero=false;
    }
}
System.out.println();
}

//------------------------------------
//------------------------------------

private static void CalcularPorcentaje(ArrayList<String> baloncesto) {
double ocupados=0.0;
for(int i=0; i<baloncesto.size();i++){
    if(!baloncesto.get(i).equals("")){
        ocupados++;
    }
} 
double porcentaje = ocupados/5.0*100.0;
System.out.println("El equipo esta completo al " + porcentaje + "%");
}

//------------------------------------
//------------------------------------

private static void Salir(ArrayList<String> baloncesto) {
baloncesto.clear();
System.out.println("Programa cerrado");
}
}


import java.util.ArrayList;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class pilas {
    static Scanner scanner = new Scanner(System.in);
    static int[] pila = new int[10];
    static ArrayList<Integer> pila2 = new ArrayList<>();
    public static int menu(){
        
        System.out.println("1 - ampliar");
        System.out.println("2 - desampliar");
        System.out.println("3 - mostrar el primero");
        System.out.println("4 - mostrar el ultimo");
        return scanner.nextInt();
    }
    public static void main(String[] args) {
        // TODO code application logic here
        
        int ops;
        while(true){
            String a = "";
            for (int i = 0; i <pila2.size();i++){
                a += pila2.get(i) + "; ";
            }
            System.out.println(a);
            ops = menu();
            
            switch(ops){
                case 1:
                    ampliar();
                    break;
                case 2:
                    desampliar();
                    break;
                case 3:
                    primernumero();
                    break;

                case 4:

                    ultimonumero();
                    break;
            }
        }
    }
    public static void ampliar(){
        System.out.println("que numero deseas poner?");
        int num1 = scanner.nextInt();
        if (pila2.size() == 10 && num1 <0){
            System.out.println("pila esta llena y numero es negativo tonto");
            return;
        }
        if (num1 <0){
            System.out.println("numero es negativo");
            return;
        }
        if (pila2.size() == 10){
            System.out.println("pila esta llena");
            return;
        }
        pila2.add(num1);
    }
    public static void desampliar(){
        if (pila2.isEmpty()){
            System.out.println("No hay nada que desampliar...");
            return;
        }
        pila2.removeLast();
    }
    public static void ultimonumero(){
        if (pila2.isEmpty()){
            System.out.println("No hay nada que mostrar...");
            return;
        }
        System.out.println(pila2.getLast() + " es el numero ultimo");
    }
    public static void primernumero(){
        if (pila2.isEmpty()){
            System.out.println("No hay nada que mostrar...");
            return;
        }
        System.out.println("Primer numero es "+pila2.getFirst());
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package folder;

import java.util.ArrayList;
import java.util.Scanner;

public class reloj2_nuevo {
    static Scanner scanner2 = new Scanner(System.in);
    static ArrayList<Integer> hora22 = new ArrayList<>();


    public static int menu2(){
        System.out.println("1 - adelantar hora");
        System.out.println("2 - retrasar hora");
        System.out.println("3 - adelantar minuto");
        System.out.println("4 - retrasar minuto");
        return scanner2.nextInt();
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        for (int i = 0; i<4; i++){
            hora22.add(0);
        }
        int onc;
        while(true){
            mostrarReloj2();
            onc = menu2();
            switch(onc){
                case 1:
                    adelantarHora2();
                    break;
                case 2:
                    retrasarHora2();
                    break;
                case 3:
                    adelantarMinuto2();
                    break;
                case 4:
                    retrasarMinuto2();
                    break;
                    
            }
        }
        
        
    }
    
    public static void mostrarReloj2(){
        System.out.println("" + hora22.get(0)+hora22.get(1)+":"+hora22.get(2)+hora22.get(3));
    }
    public static void horaCheck(int a){
        if (a == 0){
            hora22.set(1,(hora22.get(1)+1));
            if (hora22.get(0) == 2 && hora22.get(1) == 4){
                hora22.set(0,0);
                hora22.set(1,0);
            }

            if (hora22.get(1) == 10){
            
               hora22.set(0,(hora22.get(0)+1));
               hora22.set(1,0);
            }
        }    
        if (a == 1){
        
        if (hora22.get(1) == -1 && hora22.get(0) != 0){
            hora22.set(0,(hora22.get(0)-1));
            hora22.set(1,9);
        }
        if (hora22.get(1) == -1 && hora22.get(0) == 0){
                hora22.set(0, 2);
                hora22.set(1,3);
            }}
    
    }
    public static void adelantarHora2(){
        
        horaCheck(0);
    }
    public static void retrasarHora2(){
        hora22.set(1,(hora22.get(1)-1));
        if (hora22.get(1) == -1){
            horaCheck(1);
            
        }
    }   
    public static void adelantarMinuto2(){
        hora22.set(3,(hora22.get(3)+1));
        if (hora22.get(3) == 10){
            if(hora22.get(2) != 5){
                hora22.set(2,(hora22.get(2)+1));
                hora22.set(3,0);
            }
            else{

                hora22.set(2,0);
                hora22.set(3,0);
                horaCheck(0);
            }
        }
    }
    public static void retrasarMinuto2(){
        hora22.set(3,(hora22.get(3)-1));
        if (hora22.get(3) == -1){
            hora22.set(2,(hora22.get(2)-1));
            hora22.set(3, 9);
        }
        if (hora22.get(2) == -1){
                hora22.set(1,(hora22.get(1)-1));
                hora22.set(2,5);
                hora22.set(3,9);
                horaCheck(1);                
            }
    }
} 
    

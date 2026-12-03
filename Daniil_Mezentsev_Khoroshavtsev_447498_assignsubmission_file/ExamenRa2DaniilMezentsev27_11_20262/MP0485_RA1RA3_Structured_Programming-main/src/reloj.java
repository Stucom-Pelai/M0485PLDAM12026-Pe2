
import java.util.Scanner;

public class reloj {
    static Scanner scanner = new Scanner(System.in);
    static int[] hora = new int[4];

    public static int menu(){
        System.out.println("1 - adelantar hora");
        System.out.println("2 - retrasar hora");
        System.out.println("3 - adelantar minuto");
        System.out.println("4 - retrasar minuto");
        return scanner.nextInt();
    }
    public static void main(String[] args) {
        // TODO code application logic here
        for (int i = 0; i<4; i++){
            hora[i] = 0;
        }
        int onc;
        while(true){
            mostrarReloj();
            onc = menu();
            switch(onc){
                case 1:
                    adelantarHora();
                    break;
                case 2:
                    retrasarHora();
                    break;
                case 3:
                    adelantarMinuto();
                    break;
                case 4:
                    retrasarMinuto();
                    break;
                    
            }
        }
        
        
    }
    public static void mostrarReloj(){
        System.out.println("" + hora[0]+hora[1]+":"+hora[2]+hora[3]);
    }
    public static void horaCheck(int a){
        if (a == 0){
            hora[1] += 1;
            if (hora[0] == 2 && hora[1] == 4){
                hora[0] = 0;
                hora[1] = 0;
            }

            if (hora[1] == 10){
            
               hora[0] += 1; 
               hora[1] = 0;
            }
        }    
        if (a == 1){
        
        if (hora[1] == -1 && hora[0] != 0){
            hora[0] -= 1; 
            hora[1] = 9;
        }
        if (hora[1] == -1 && hora[0] == 0){
                hora[0] = 2;
                hora[1] = 3;
            }}
    
    }
    public static void adelantarHora(){
        
        horaCheck(0);
    }
    public static void retrasarHora(){
        hora[1] -= 1;
        if (hora[1] == -1){
            horaCheck(1);
            
        }
    }   
    public static void adelantarMinuto(){
        hora[3] += 1;
        if (hora[3] == 10){
            if(hora[2] != 5){
                hora[2] +=1;
                hora[3] = 0;
            }
            else{

                hora[2] = 0;
                hora[3] = 0;
                horaCheck(0);
            }
        }
    }
    public static void retrasarMinuto(){
        hora[3] -= 1;
        if (hora[3] == -1){
            hora[2] -=1;
            hora[3] = 9;
        }
        if (hora[2] == -1){
                hora[1] -= 1;
                hora[2] = 5;
                hora[3] = 9;
                horaCheck(1);                
            }
    }
} 
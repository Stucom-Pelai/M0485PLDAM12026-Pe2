package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, conditional <hr/><br/>
 * <img src="../../../../javadoc/resources/P01_SpeedingTicket.png">
 */
public class P01_SpeedingTicket {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int num = scanner.nextInt();
        if (num > 120){
            System.out.print("Speeding ticket!");
        }
        else{
            System.out.print(num);
        }
    }
}

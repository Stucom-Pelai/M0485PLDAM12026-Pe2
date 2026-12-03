package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P11_Password.png">
 */
public class P11_Password {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Password?");
        String sa = scan.nextLine();
        if (sa.equals("Caput Draconis")){
        System.out.print("Welcome!");
        }
        else{
            System.out.print("Off with you!");
        }
        // Write your program here
        // Hint: Compare entered password with the correct one
    }
}

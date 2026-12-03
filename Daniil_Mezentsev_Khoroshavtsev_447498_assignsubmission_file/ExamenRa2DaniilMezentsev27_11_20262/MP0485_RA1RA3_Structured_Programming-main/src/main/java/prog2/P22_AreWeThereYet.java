package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P22_AreWeThereYet.png">
 */
public class P22_AreWeThereYet {

    public static void main(String[] args) {
        
        
        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.println("Give a number:");
             // Write your program here
             // Hint: Read yes/no input and break loop if user says no
            String a = scanner.nextLine();
            if (a.equals("4")){
                break;
            }
        }
        // Write your program here
        // Hint: Loop until user enters the target location name
       
    }
}

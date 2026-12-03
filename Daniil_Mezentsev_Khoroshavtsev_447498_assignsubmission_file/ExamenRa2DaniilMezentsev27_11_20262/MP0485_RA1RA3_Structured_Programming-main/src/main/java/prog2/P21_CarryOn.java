package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P21_CarryOn.png">
 */
public class P21_CarryOn {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);        
       
        while (true){
            System.out.println("Shall we carry on?");
             // Write your program here
             // Hint: Read yes/no input and break loop if user says no
            String a = scanner.nextLine();
            if (a.equals("no")){
                break;
            }
        }
    }
}

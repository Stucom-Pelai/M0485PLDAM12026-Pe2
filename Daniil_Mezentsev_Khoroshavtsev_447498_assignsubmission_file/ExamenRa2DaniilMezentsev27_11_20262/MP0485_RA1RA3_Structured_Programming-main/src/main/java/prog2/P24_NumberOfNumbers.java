package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P24_NumberOfNumbers.png">
 */
public class P24_NumberOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Write your program here
        // Hint: Count how many numbers are input until user enters 0
        for (int i = 0;true; i++){
            System.out.println("Give a number:");
            int ans = scanner.nextInt();
            if (ans == 0){
                System.out.print("Number of numbers: "+i);
                break;
            }
        }
    }
}

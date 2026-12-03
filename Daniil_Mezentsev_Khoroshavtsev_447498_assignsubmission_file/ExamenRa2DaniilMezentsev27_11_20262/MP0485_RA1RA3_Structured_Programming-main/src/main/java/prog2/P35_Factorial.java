package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P35_Factorial.png">
 */
public class P35_Factorial {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       System.out.println("Give a number: ");
       int num = scanner.nextInt();
       int num1 = num +1;
       int num3 = 1;
       for (int i = 1; i < num1; i++){
           num3 = num3 * i;
       }
       System.out.print("Factorial: " + num3);
        // Write your program here
        // Hint: Calculate factorial (n! = n * (n-1) * ... * 1) using a for loop

        }
}

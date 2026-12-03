package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P33_SumOfASequence.png">
 */
public class P33_SumOfASequence {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        // Hint: Calculate sum of numbers in a sequence using a for loop
       System.out.println("Last number? ");
       int num = scanner.nextInt();
       int num1 = num +1;
       int num3 = 0;
       for (int i = 0; i < num1; i++){
           num3 += i;
       }
       System.out.print("The sum is " + num3);
    }
}

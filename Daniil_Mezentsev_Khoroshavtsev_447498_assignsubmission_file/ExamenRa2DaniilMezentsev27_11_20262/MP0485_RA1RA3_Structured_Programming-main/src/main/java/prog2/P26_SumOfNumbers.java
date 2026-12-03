package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P26_SumOfNumbers.png">
 */
public class P26_SumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Write your program here
        // Hint: Sum all input numbers until user enters 0
        int total = 0;
        while (true){
            System.out.println("Give a number:");
            int ans = scanner.nextInt();
            total += ans;
            if (ans == 0){
                System.out.println("Sum of the numbers: "+total);
                break;
            }
        }
        
    }
}

package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, do while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P27_NumberAndSumOfNumbers.png">
 */
public class P27_NumberAndSumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int total = 0;
        
        // Write your program here
        // Hint: Use do-while to read numbers and print count and sum
        for (int i = 0;true; i++){
            System.out.println("Give a number:");
            int ans = scanner.nextInt();
            total += ans;
            if (ans == 0){
                System.out.print("Number of numbers: "+i);
                System.out.println("Sum of the numbers: "+total);
                break;
            }
        }
    }
}

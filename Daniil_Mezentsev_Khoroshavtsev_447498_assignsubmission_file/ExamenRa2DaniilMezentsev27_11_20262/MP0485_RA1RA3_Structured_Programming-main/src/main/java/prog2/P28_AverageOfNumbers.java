package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, do while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P28_AverageOfNumbers.png">
 */
public class P28_AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double total = 0;
        // Write your program here
        // Hint: Use do-while loop to read numbers and calculate average
        System.out.println("Give a number:");
        int ans = scanner.nextInt();
        total += ans;
        for (int i = 0;true; i++){
            
            if (ans == 0 && i != 0){
                System.out.println("Average of the numbers: "+(total / i));
                break;
            }
            if (ans == 0 && i == 0){
                System.out.println("Average of the numbers: "+(0.0));
                break;
            }
            else{
                System.out.println("Give a number:");
                ans = scanner.nextInt();
                total += ans;
            }
        }
    }
}

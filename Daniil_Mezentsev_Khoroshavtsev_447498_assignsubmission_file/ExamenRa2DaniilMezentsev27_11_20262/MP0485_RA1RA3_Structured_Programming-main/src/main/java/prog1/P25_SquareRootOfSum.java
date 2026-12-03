package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data <br/>
 *   <img src="../../../../javadoc/resources/P25_SquareRootOfSum.png"/>
 * </div>
 */
public class P25_SquareRootOfSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        System.out.println(Math.sqrt(num1+num2));

        // Write your program here
        // Hint: Read two numbers, sum them, and print the square root using Math.sqrt()
    }
}

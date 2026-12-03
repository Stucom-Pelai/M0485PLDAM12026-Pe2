package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data <br/>
 *   <img src="../../../../javadoc/resources/P16_SumOfTwoNumbers.png"/>
 * </div>
 */
public class P16_SumOfTwoNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give the first number:");
        int num1 = scanner.nextInt();
        System.out.println("Give the second number:");
        int num2 = scanner.nextInt();
        int num3 = num2 + num1;
        System.out.println("The sum of the numbers is " + num3);
        // Write your program here
        // Hint: Read two numbers and print their sum

    }
}

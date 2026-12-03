package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data <br/>
 *   <img src="../../../../javadoc/resources/P17_SumOfThreeNumbers.png"/>
 * </div>
 */
public class P17_SumOfThreeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give the first number:");
        int num1 = scanner.nextInt();
        System.out.println("Give the second number:");
        int num2 = scanner.nextInt();
        System.out.println("Give the third number:");
        int num3 = scanner.nextInt();
        int num4 = num2 + num1 + num3;
        System.out.println("The sum of the numbers is " + num4);
        // Write your program here
        // Hint: Read three numbers and print their sum

    }
}

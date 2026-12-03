package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data <br/>
 *   <img src="../../../../javadoc/resources/P23_SimpleCalculator.png"/>
 * </div>
 */
public class P23_SimpleCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give the first number:");
        int num1 = scanner.nextInt();
        System.out.println("Give the second number:");
        int num2 = scanner.nextInt();
        int num3 = num1 + num2;
        int num4 = num1 - num2;
        int num5 = num1 * num2;
        double num6 = num1 / num2;
        System.out.println(num1+" + "+num2+" = " + num3);
        System.out.println(num1+" - "+num2+" = " + num4);
        System.out.println(num1+" * "+num2+" = " + num5);
        System.out.println(num1+" / "+num2+" = " + num6);
        // Write your program here
        // Hint: Read two numbers and an operation, then calculate the result
    }
}

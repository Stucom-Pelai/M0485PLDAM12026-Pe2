package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, logical operator <hr/><br/>
 * <img src="../../../../javadoc/resources/P16_CounterDigits.png">
 */
public class P16_CounterDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Write your program here
        // Hint: Count digits by dividing by 10 in a loop until number becomes 0
        System.out.println("Enter number between 0 - 99,999:");
        int num = scanner.nextInt();
        if (num < 0 || num > 99999){
            System.out.print("Number out of range.");
        }
        else if (num < 10){
        System.out.print("It has 1 digit.");
        }
        else if (num < 100){
        System.out.print("It has 2 digits.");
        }        
        else if (num < 1000){
        System.out.print("It has 3 digits.");
        }
        else if (num < 10000){
        System.out.print("It has 4 digits.");
        }
        else if (num < 100000){
        System.out.print("It has 5 digits.");
        }
    }
}

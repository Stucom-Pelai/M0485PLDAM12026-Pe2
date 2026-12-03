package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P06_LargerThanOrEqualTo.png">
 */
public class P09_ComparingNumbers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("give the first number:");
        int num1 = scan.nextInt();
        System.out.println("give the second number:");
        int num2 = scan.nextInt();
        if(num1==num2){
            System.out.print("The numbers are equal!");
        }
        else{ if (num1>num2){
                System.out.print(num1+" is greater that "+num2+".");
            }
            else {
                System.out.print(num1 + " is smaller that "+num2+".");
            }
        }
        // Write your program here
        // Hint: Compare two numbers and check if first is >= second
    }
}

package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, switch statement <hr/><br/>
 * <img src="../../../../javadoc/resources/P18_NumberToWord.png">
 */
public class P18_NumberToWord {
    public static void main(String[] args) {
        System.out.println("Enter a numeric grade");
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        switch (a) {
            case 0:
                System.out.print("ZERO");
            case 1:
                System.out.print("ONE");
            case 2:
                System.out.print("TWO");
            case 3:
                System.out.print("THREE");
            case 4:
                System.out.print("FOUR");
            case 5:
                System.out.print("FIVE");
            case 6:
                System.out.print("SIX");
            case 7:
                System.out.print("SEVEN");
            case 8:
                System.out.print("EIGHT");
            case 9:
                System.out.print("NINE");
            case 10:
                System.out.print("TEN");
            default:
                System.out.print("Invalid grade.");
            }
        

        // Write your program here
        // Hint: Use switch statement to convert number (1-7) to day names
    }
}

package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P12_Same.png">
 */
public class P12_Same {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the first string:");
        String sa = scan.nextLine();
        System.out.println("Enter the second string:");
        String sa2 = scan.nextLine();
        if (sa.equals(sa2)){
            System.out.print("Same");
        }
        else {
            System.out.print("Different");
        }
        // Write your program here
        // Hint: Check if two input strings are identical
    }
}

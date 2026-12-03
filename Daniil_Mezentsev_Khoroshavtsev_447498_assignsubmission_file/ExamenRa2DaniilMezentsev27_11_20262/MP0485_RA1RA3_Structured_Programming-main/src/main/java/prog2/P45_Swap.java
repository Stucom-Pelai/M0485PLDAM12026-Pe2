package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> array, get and set values
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P45_Swap.png">
 */
public class P45_Swap {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.println("Reading numbers:");

        for (int i = 0; i < 5; i++) {
            System.out.println("Number:");
            numbers[i] = sc.nextInt();
        }

        boolean increasing = true;
        boolean decreasing = true;
        boolean equal = true;

        for (int i = 1; i < 5; i++) {
            if (numbers[i] <= numbers[i - 1]) {
                increasing = false;
            }

            if (numbers[i] >= numbers[i - 1]) {
                decreasing = false;
            }

            if (numbers[i] != numbers[0]) {
                equal = false;
            }
        }

        if (equal) {
            System.out.println("All numbers are equal.");
        } else if (increasing) {
            System.out.println("Increasing sequence.");
        } else if (decreasing) {
            System.out.println("Decreasing sequence.");
        } else {
            System.out.println("Unordered sequence.");
        }

        sc.close();
        // Write your program here
        // Hint: Read two array indices and swap their values
        
    }

}

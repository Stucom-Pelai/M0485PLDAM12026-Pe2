package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> array, searching values
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P46_IndexWasNotFound.png">
 */
public class P46_IndexWasNotFound {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = new int[10];
        Scanner sc = new Scanner(System.in);

        int[] numbers = {7, 2, 9, 1, 3};

        System.out.println("Search for?");
        int search = sc.nextInt();

        int index = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == search) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println(search + " is at index " + index + ".");
        } else {
            System.out.println(search + " was not found.");
        }

        sc.close();
        // Write your program here
        // Implement the search functionality here
        
    }

}

package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P31_Days2Weeks.png"/>
 * </div>
 */
public class P31_Days2Weeks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int mins1 = scanner.nextInt();
        double hours = mins1 / 7;
        int mins2 = mins1 - (((int) hours) * 7);
        System.out.println(((int) hours) + " weeks and " + mins2 + " days");
        // Write your program here
        // Hint: Convert days to weeks and remaining days using / and %
        
        scanner.close();
    }
}

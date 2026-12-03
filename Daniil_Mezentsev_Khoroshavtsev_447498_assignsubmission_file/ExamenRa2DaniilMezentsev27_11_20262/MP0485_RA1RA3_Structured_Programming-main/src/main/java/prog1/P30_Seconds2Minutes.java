package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P30_Seconds2Minutes.png"/>
 * </div>
 */
public class P30_Seconds2Minutes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int mins1 = scanner.nextInt();
        double hours = mins1 / 60;
        int mins2 = mins1 - (((int) hours) * 60);
        System.out.println(((int) hours) + " minutes and " + mins2 + " seconds");
        // Write your program here
        // Hint: Convert seconds to minutes and seconds using / and %
        
        scanner.close();
    }
}

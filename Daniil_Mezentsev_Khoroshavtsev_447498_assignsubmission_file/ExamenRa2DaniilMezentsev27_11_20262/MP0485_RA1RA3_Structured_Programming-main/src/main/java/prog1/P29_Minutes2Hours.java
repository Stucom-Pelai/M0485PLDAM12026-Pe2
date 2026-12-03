package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P29_Minutes2Hours.png"/>
 * </div>
 */
public class P29_Minutes2Hours {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int mins1 = scanner.nextInt();
        double hours = mins1 / 60;
        int mins2 = mins1 - (((int) hours) * 60);
        System.out.println(((int) hours) + " hours and " + mins2 + " minutes");
        // Write your program here
        // Hint: Convert minutes to hours and remaining minutes using / and %
        // Read number
        
        // Calculate hours and minutes

        // Print hours and minutes
        
        scanner.close();
    }
}

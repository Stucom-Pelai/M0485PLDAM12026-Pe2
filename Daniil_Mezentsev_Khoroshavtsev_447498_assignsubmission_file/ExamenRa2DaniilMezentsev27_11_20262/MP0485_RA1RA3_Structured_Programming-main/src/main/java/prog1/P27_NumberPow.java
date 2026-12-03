package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Type conversions</strong><br/>
 *   Program to calculate data with Math methods<br/>
 *   <img src="../../../../javadoc/resources/P27_NumberPow.png"/>
 * </div>
 */
public class P27_NumberPow {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a1 = scanner.nextInt();
        double a2 = Math.pow(a1,2);
        double a3 = Math.pow(a1,3);
        double a4 = Math.pow(a1,4);
        System.out.println((int) a2);
        System.out.println((int) a3);
        System.out.println((int) a4);

        
        // Write your program here
        // Hint: Use Math.pow() to calculate powers of a number
        // Read number
                
        // Calculate pows using double format        

        // Print result of three pows as integer
                
        scanner.close();
    }
}

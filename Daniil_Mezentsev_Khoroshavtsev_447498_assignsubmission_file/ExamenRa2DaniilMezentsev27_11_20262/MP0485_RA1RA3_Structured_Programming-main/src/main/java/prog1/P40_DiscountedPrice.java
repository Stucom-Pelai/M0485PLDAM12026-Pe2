package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators and Constants</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P40_DiscountedPrice.png"/>
 * </div>
 */
public class P40_DiscountedPrice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean driveLis = scanner.nextBoolean();
        boolean driveLis2 = scanner.nextBoolean();
        boolean driveLis3 = scanner.nextBoolean();
        System.out.print((driveLis && driveLis3) || (driveLis2 && driveLis3));
        // Write your program here
        // Hint: Read price and discount percentage, then calculate final price
        
    }
}

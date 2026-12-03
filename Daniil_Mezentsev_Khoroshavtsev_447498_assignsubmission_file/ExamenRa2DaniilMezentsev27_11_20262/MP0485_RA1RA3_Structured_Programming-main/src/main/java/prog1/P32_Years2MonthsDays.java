package main.java.prog1;
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P32_Years2MonthsDays.png"/>
 * </div>
 */
public class P32_Years2MonthsDays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int mins1 = scanner.nextInt();
        
        System.out.println((mins1) + " years = " + (mins1 * 12) + " months = " +(mins1 * 360)+" days");
        // Hint: Convert years to months and days, then calculate remaining days
        
        scanner.close();
    }
}

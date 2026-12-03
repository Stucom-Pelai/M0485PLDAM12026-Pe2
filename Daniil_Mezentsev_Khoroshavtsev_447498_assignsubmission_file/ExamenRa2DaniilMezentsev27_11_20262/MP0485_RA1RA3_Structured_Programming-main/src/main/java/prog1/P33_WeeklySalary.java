package main.java.prog1;
import java.util.Locale;
import java.util.Scanner;

import java.text.DecimalFormat;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P33_WeeklySalary.png"/>
 * </div>
 */
public class P33_WeeklySalary {
    private static final DecimalFormat df = new DecimalFormat("0.00");
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); // dot as decimal separator
        
        int work = scanner.nextInt();
        double hours = scanner.nextDouble();
        double salary = work * hours;
        System.out.println("Weekly salary: " + df.format(salary).replace(',', '.'));

        
        // Write your program here
        // Hint: Calculate weekly salary by multiplying hourly rate by 40 hours
        
        scanner.close();
    }
}

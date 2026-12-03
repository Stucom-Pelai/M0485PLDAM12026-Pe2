package main.java.prog1;

import java.util.Random;

/**
 * <div class="block">
 * <strong>Generate random numbers with Random and increments
 * operator</strong><br/>
 * Program to calculate data<br/>
 * <img src="../../../../javadoc/resources/P45_WeeklySales.png"/>
 * </div>
 */
public class P45_WeeklySales {

    public static void main(String[] args) {
        Random random = new Random();        
        int dias = 1;
        int sumadias =0;
        for (int i = 1; i<=7; i++){
            int d1 = random.nextInt(150) + 51;
            dias += d1;
            sumadias += d1;
            System.out.println("Day "+i+": $"+d1);
        // Write your program here
        // Hint: Generate random daily sales for each day of the week
        }
        int b=sumadias;
        System.out.println("Total sales this week(7 days): $" + b);
    }

}

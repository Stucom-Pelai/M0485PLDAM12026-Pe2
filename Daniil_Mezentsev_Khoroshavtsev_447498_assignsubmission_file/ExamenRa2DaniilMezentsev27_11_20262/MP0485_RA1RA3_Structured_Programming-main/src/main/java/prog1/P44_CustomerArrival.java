package main.java.prog1;

import java.util.Locale;
import java.util.Random;

/**
 * <div class="block">
 * <strong>Generate random numbers with Random and increments
 * operator</strong><br/>
 * Program to calculate data<br/>
 * <img src="../../../../javadoc/resources/P44_CustomerArrival.png"/>
 * </div>
 */
public class P44_CustomerArrival {

    public static void main(String[] args) {
        Random random = new Random();
        int llegada1 = random.nextInt(10) + 1;
        int llegada2 = random.nextInt(10) + 1 + llegada1;
        int llegada3 = random.nextInt(10) + 1 + llegada2;
        int llegada4 = random.nextInt(10) + 1 + llegada3;
        int llegada5 = random.nextInt(10) + 1 + llegada4;
        System.out.println("Customer 1 arrived at minute: " + llegada1);
        System.out.println("Customer 2 arrived at minute: " + llegada2);
        System.out.println("Customer 3 arrived at minute: " + llegada3);
        System.out.println("Customer 4 arrived at minute: " + llegada4);
        System.out.println("Customer 5 arrived at minute: " + llegada5);
        System.out.println("Average waiting time: " + (llegada5 / 5) + " minutes");
        // Write your program here
        // Hint: Simulate customer arrivals with random times and track count

        // output
        // System.out.printf(Locale.US, "Average waiting time: %.2f minutes\n", averageWait);
        
    }
}

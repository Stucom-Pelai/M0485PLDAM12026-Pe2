package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, for nested loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P39_BurguerChain.png">
 */
public class P39_BurguerChain {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int restaurants = 3;
        int days = 7;
        
        System.out.println("Weekly Burger Sales Report");
        System.out.println();
        for (int i = 1; i <= restaurants; i++){
            int sum = 0;
            System.out.println("Restaurant "+i+":");
            for (int i2 = 1; i2<=days; i2++){
                System.out.println("Enter sales for day "+i2+":");
                int ans = scanner.nextInt();
                if (ans < 50){
                    System.out.println(ans+"!");
                }
                sum += ans;
            }
            System.out.println("Total: "+sum+" burgers");
        }
        
        // Write your program here
        // Hint: Use nested loops to display restaurant sales for each day
        
    }
}

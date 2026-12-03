package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, logical operator <hr/><br/>
 * <img src="../../../../javadoc/resources/P15_GiftTax.png">
 */
public class P15_GiftTax {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Value of the gift?");
        int po = scan.nextInt();
        if (po < 5000){
            System.out.println("No tax!");
        }
        else if (po < 25000){
            double tax =  100 + (po - 5000)*0.08;
            System.out.println("Tax: "+tax);
        }
        else if (po < 55000){
            double tax =  1700 + (po - 25000)*0.10;
            System.out.println("Tax: "+tax);
        }
        else if (po < 200000){
            double tax =  4700 + (po - 55000)*0.12;
            System.out.println("Tax: "+tax);
        }     
        else if (po < 1000000){
            double tax =  22100 + (po - 200000)*0.15;
            System.out.println("Tax: "+tax);

        }    
        else if (po >= 1000000){
            double tax =  142100 + (po - 1000000)*0.17;
            System.out.println("Tax: "+tax);

        }        
        // Write your program here
        // Hint: Calculate gift tax based on amount thresholds using if-else
    }
}

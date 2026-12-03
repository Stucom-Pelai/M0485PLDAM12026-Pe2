package main.java.prog1;

import java.util.Scanner;
import java.util.Locale;

/**
 * <div class="block">
 *   <strong>Reading different data</strong><br/>
 *   Program to input different data as a part of output <br/>
 *   <img src="../../../../javadoc/resources/P14_DifferentTypesOfInput.png"/>
 * </div>
 */
public class P14_DifferentTypesOfInput {

    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        scan.useLocale(Locale.US); // dot as decimal separator

        System.out.println("Give a string:");
        String name = scan.nextLine();
        
        System.out.println("Give an integer:");
        int num = scan.nextInt();

        System.out.println("Give a double:");
        Double num2 = scan.nextDouble();
        
        System.out.println("Give a boolean:");
        boolean tf = scan.nextBoolean();
        
        
        System.out.println("You gave the string "+name);
        System.out.println("You gave the integer " + num);
        System.out.println("You gave the double " + num2);
        System.out.println("You gave the boolean "+tf);
        // Write your program here
        // Hint: Read different data types (int, double, String, boolean) and print them
        
            


    }
}

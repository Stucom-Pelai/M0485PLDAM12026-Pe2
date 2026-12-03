package main.java.prog1;
import java.util.Locale;
import java.util.Scanner;

import java.text.DecimalFormat;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P34_PriceWithVAT.png"/>
 * </div>
 */
public class P34_PriceWithVAT {
    
    private static final DecimalFormat df = new DecimalFormat("0.00");
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); // dot as decimal separator
        
        double num = scanner.nextDouble();
        double tax = (num / 100)*21;
        System.out.println("Total price with VAT: "+df.format(tax+num).replace(',', '.'));
        // Write your program here
        // Hint: Calculate final price by adding VAT (21%) to the base price
        
        scanner.close();
    }
}

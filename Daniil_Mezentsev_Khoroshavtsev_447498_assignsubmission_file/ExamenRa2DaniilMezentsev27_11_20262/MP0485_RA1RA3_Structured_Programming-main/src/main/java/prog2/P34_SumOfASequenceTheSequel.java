package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P34_SumOfASequenceTheSequel.png">
 */
public class P34_SumOfASequenceTheSequel {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("First number?");
        int num = scanner.nextInt();
        
        System.out.println("Last number? ");
        int num2 = scanner.nextInt();
        int num1 = num2 + 1;
        int num3 = 0;
        for (int i = num; i<num1; i++){
            num3 += i;
            
        }
        System.out.println("The sum is "+num3);
        // Write your program here
        // Hint: Sum numbers using formula or loop (more complex pattern)
    }
}

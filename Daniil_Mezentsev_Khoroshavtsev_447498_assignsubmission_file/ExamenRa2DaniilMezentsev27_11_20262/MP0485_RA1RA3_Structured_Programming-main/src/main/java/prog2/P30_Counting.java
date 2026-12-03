package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P30_Counting.png">
 */
public class P30_Counting {

    public static void main(String[] args) {
    	Scanner scanner = new Scanner(System.in);
        
        // Write your program here
        // Hint: Print numbers from 1 to n using a for loop
        int num = scanner.nextInt();
        for (int i = 0; true; i += 1){
            if (i > num){
                break;
            }
            else{
                System.out.println(i);
            }
        }
    }
}

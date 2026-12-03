package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P25_NumberOfNegativeNumbers.png">
 */
public class P25_NumberOfNegativeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        for (int i = 0;true;){
            System.out.println("Give a number:");
            int ans = scanner.nextInt();
            if (ans < 0){
                i++;
            }
            if (ans == 0){
                System.out.print("Number of negative numbers: "+i);
                break;
            }
        }
    }
}

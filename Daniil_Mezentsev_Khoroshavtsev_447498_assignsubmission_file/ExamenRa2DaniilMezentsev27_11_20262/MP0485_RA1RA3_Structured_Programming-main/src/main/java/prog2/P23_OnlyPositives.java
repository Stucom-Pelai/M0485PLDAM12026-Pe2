package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P23_OnlyPositives.png">
 */
public class P23_OnlyPositives {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.println("Give a number:");
            int ans = scanner.nextInt();
            if (ans < 0){
                System.out.println("Unsuitable number");
            }
            else if (ans == 0){
                break;
                
            }
            else{
                System.out.println(ans * ans);
            }
        }
        // Write your program here
        // Hint: Read numbers in loop and stop when user enters non-positive (0 or negative)
        
    }
}

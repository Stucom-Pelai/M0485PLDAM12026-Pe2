package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P29_AverageOfPositiveNumbers.png">
 */
public class P29_AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double total = 0;
        // Write your program here
        // Hint: Use do-while loop to read numbers and calculate average
        int ans = scanner.nextInt();
        if (ans >0){
            total += ans;
        }
        double rep = 0.0;
        if (ans > 0){
            for (int i = 1;true; i++){
            
                if (ans == 0 && total != 0){
                    rep = i;
                    break;
                }
                if (ans == 0 && total == 0){
                    System.out.println("Cannot calculate the average");
                    break;
                }
                else{
                    ans = scanner.nextInt();
                    if (ans > 0.0){
                        total += ans;
                    }
                    else{
                        i -= 1;
                    }
                }
            }
        }
        else{
            for (int i = 0;true; i++){

                if (ans == 0 && total != 0){
                    rep = i;
                    break;
                }
                if (ans == 0 && total == 0){
                    System.out.println("Cannot calculate the average");
                    break;
                }
                else{
                    ans = scanner.nextInt();
                    if (ans > 0.0){
                        total += ans;
                    }
                    else{
                        i -= 1;
                    }
                }
            }
        }
        
        System.out.println(rep + "!" + total + "!" + (total / rep));
        // Write your program here
        // Hint: Calculate average of only positive numbers input
        
    }
}

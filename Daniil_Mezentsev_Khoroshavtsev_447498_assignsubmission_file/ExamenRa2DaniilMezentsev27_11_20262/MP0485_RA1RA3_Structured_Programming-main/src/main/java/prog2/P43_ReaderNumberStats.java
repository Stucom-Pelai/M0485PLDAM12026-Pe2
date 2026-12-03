package main.java.prog2;

import java.util.Locale;
import java.util.Scanner;
/**
 * <b>Content</b> array, get and set values
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P43_ReaderNumberStats.png">
 */
public class P43_ReaderNumberStats {
    public static void main(String[] args) {
        // Write your program here
        // Hint: Read array, find min, max, and calculate average
        Scanner scanner = new Scanner(System.in);
        double pos= 0;
        double neg = 0;
        int zer= 0;
        double negn = 0;
        double posn = 0;
        for (int i=0;i<5;i++){
            System.out.println("Enter a number: ");
            int ans = scanner.nextInt();
            if (ans < 0){
                neg += ans;
                negn += 1;
            }
            else if(ans>0){
                pos += ans;
                posn += 1;
            }
            else if(ans==0){
                zer += 1;
            }
            
        }
        System.out.println("Average of positive numbers: "+ (pos/posn));
        System.out.println("Average of negative numbers: "+ (neg/negn));
        System.out.println("Count of zeros: "+zer);
        
    }
}

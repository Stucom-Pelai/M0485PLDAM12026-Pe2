package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b>: flow control, date logic (fixed 30-day months)<br/>
 * <img src="../../../../javadoc/resources/P19_NextDate.png"/>
 */
public class P19_NextDate {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter day:");
        int sec = scanner.nextInt();
        System.out.println("Enter month:");
        int min = scanner.nextInt();
        System.out.println("Enter year:");
        int hours = scanner.nextInt();
        boolean por = true;
        sec++;

        while (por){
            if (sec >= 30){
                sec -= 30;
                min++;
            }
            else if (min >= 12){
                min -= 12;
                hours++;
            }
            else{
                por = false;
            }
        }
        System.out.print(sec+"/"+min+"/"+hours);
        // Hint: Calculate next date handling day/month/year rollover (assume 30 days/month)
       
    }
}

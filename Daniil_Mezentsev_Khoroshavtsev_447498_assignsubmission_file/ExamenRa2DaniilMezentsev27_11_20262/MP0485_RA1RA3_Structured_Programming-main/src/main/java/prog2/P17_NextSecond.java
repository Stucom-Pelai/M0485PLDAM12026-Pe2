package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, conditional, time logic <hr/><br/>
 * <img src="../../../../javadoc/resources/P17_NextSecond.png">
 */
public class P17_NextSecond {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter hours:");
        int hours = scanner.nextInt();
        System.out.println("Enter minutes:");
        int min = scanner.nextInt();
        System.out.println("Enter seconds:");
        int sec = scanner.nextInt();
        boolean por = true;
        sec++;

        while (por){
            if (sec >= 60){
                sec -= 60;
                min++;
            }
            else if (min >= 60){
                min -= 60;
                hours++;
            }
            else if (hours >= 24){
                hours -= 24;

            }
            else{
                por = false;
            }
        }
        System.out.print("Time: "+hours+":"+min+":"+sec);
        // Write your program here
        // Hint: Calculate next second, handling rollover at 60 seconds
    }
}

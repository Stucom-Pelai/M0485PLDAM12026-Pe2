package main.java.prog2;

import java.time.Year;
import java.util.Scanner;

/**
 * <b>Content</b> flow control, date logic with Year class <hr/><br/>
 * <img src="../../../../javadoc/resources/P20_AccurateNextDate.png">
 */
public class P20_AccurateNextDate {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter day:");
        int sec = scanner.nextInt();
        System.out.println("Enter month:");
        int min = scanner.nextInt();
        System.out.println("Enter year:");
        int hours = scanner.nextInt();
        sec++;
        if (hours < 0){
            hours = 0;
        }
        switch (min) {
            case 4:
            case 6:
            case 9:
            case 11:
                if (sec > 30) {
                    sec -= 30;
                    min++;
                }
                if (min > 12) {
                    min -= 12;
                    hours++;
                }
                break;
                
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                if (sec > 31) {
                    sec -= 31;
                    min++;
                }
                if (min > 12) {
                    min -= 12;
                    hours++;
                }

                break;
            case 2:
                if (Year.isLeap(hours)){
                    if (sec > 29){
                        sec -= 29;
                        min++;
                    }
                    if (min > 12) {
                    min -= 12;
                    hours++;
                    }
                }
                else if (sec>28){
                    sec -= 28;
                    min++;
                    
                }
                if (min > 12) {
                    min -= 12;
                    hours++;
                    }
                
           
        }

//        while (por) {
//            if (sec >= 28) {
//                switch (min) {
//                    case 1:
//                        if (sec > 31) {
//                            sec -= 31;
//                            min++;
//                        }
//                    case 2:
//                        if (sec > 28) {
//                            if (Year.isLeap(min)) {
//                                if (sec > 29) {
//                                    sec -= 29;
//                                    min++;
//                                } else {
//
////                                }
////                            }
////                        }
//                }
//
//            } else if (min >= 12) {
//                min -= 12;
//                hours++;
//            } else {
//                por = false;
//            }
//        }
        System.out.print(sec + "/" + min + "/" + hours);
        // Hint: Use Year.isLeap() to calculate accurate next date with proper month lengths

    }
}

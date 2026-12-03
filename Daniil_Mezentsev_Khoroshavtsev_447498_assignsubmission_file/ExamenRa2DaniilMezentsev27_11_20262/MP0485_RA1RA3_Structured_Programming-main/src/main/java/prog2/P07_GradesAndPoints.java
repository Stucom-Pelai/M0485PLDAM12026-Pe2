package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P07_GradesAndPoints.png">
 */
public class P07_GradesAndPoints {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        // Write your program here
        // Hint: Convert grade to points (A=5, B=4, C=3, D=2, F=1) using if-else
        System.out.println("Give points [0-100]:");
        int po = scan.nextInt();
        if (po < 0){
            System.out.println("impossible!");
        }
        else if (po < 50){
            System.out.println("failed");
        }
        else if (po < 60){
            System.out.println("1");
        }
        else if (po < 70){
            System.out.println("2");
        }     
        else if (po < 80){
            System.out.println("3");

        }    
        else if (po < 90){
            System.out.println("4");
        }        
        else if (po < 101){
            System.out.println("5");
        }
        else if (po > 100){
            System.out.println("incredible!");
        }
    }
}

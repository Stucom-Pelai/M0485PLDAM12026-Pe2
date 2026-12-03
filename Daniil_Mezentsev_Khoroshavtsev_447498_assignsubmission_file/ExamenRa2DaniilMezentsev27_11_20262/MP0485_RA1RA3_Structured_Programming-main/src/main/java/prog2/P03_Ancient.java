package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, comparison operators <hr/><br/>
 * <img src="../../../../javadoc/resources/P03_Ancient.png">
 */
public class P03_Ancient {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        System.out.println("Give a number:");
        if (num < 2015){
            System.out.print("Ancient history!");
        }
    }
}

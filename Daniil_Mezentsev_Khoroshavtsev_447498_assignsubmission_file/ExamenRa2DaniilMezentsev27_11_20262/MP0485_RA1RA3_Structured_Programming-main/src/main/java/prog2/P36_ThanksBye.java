package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P36_ThanksBye.png">
 */
public class P36_ThanksBye {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Give numbers:");
        int sum = 0;
        int odd = 0;
        int even = 0;
        int nums = 0;
        double odd1 = 0;
        double even1 = 0;
        while (true){
            int ans = scanner.nextInt();
            if (ans == -1){
                break;
            }
            else{
                sum += ans;
                if ((ans % 2) == 0){
                    even += 1;

                }
                else {
                    odd += 1;

                }
                nums += 1;
            }
        }
        System.out.println("Thx! Bye!");
        System.out.println("Sum: " + sum);
        System.out.println("Numbers: "+nums);
        double sum1 = sum;
        System.out.println("Average: "+(sum1 / nums));
        System.out.println("Even: "+ even);
        System.out.println("Odd: "+ odd);
        // Write your program here
        // Hint: Print a pattern using nested for loops
    }
}

package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> array, get and set values
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P44_CheckOrder.png">
 */
public class P44_CheckOrder {

    public static void main(String[] args) {
        // Write your program here
        // Hint: Read array and check if it's sorted in ascending order
        Scanner scanner = new Scanner(System.in);
        System.out.println("Reading numbers:");
        int aura = 2;
        int[] ans = new int[6];
        for (int i = 0; i < 5; i++){
            System.out.println("Number:");
            ans[i] = scanner.nextInt();
        }
        
        if(ans[0]>ans[1]){
            for (int i = 1; i <5;i++){
                if (i == 4){
                    System.out.println("Decreasing sequence.");
                }
                else if (ans[i] > ans[aura]){
                    aura += 1;
                }
                else{
                    System.out.println("Unordered sequence.");
                    break;
                }
            }
        }
        else if(ans[0]<ans[1]){
            for (int i = 1; i <5;i++){
                if (i == 4){
                    System.out.println("Increasing sequence.");
                }
                else if (ans[i] < ans[aura]){
                    System.out.println(i + "+"+aura);
                    aura += 1;
                    
                }
                else{
                    System.out.println("Unordered sequence.");
                    break;
                }
            }
        }
        else if(ans[0]==ans[1]){
            for (int i = 1; i <5;i++){
                if (i == 4){
                    System.out.println("All numbers are equal.");
                }
                else if (ans[i] == ans[aura]){
                    aura += 1;
                }
                else{
                    System.out.println("Unordered sequence.");
                    break;
                }
            }
        }

        
    }
}

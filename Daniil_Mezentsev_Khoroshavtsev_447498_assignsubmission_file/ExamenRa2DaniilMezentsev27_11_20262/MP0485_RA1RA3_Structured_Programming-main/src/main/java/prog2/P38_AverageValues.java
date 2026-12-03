package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, for nested loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P38_AverageValues.png">
 */
public class P38_AverageValues {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int students = 3;
        int subjects = 4;
        double sum = 0;
        for (int i = 1; i<=students;i++){
            for (int i2 = 1; i2 <= subjects; i2++){
                System.out.println("Enter grade for Student "+i+", Subject"+i2);
                int ans = scanner.nextInt();
                sum += ans;
            }
            double average = sum / 4;
            System.out.printf("Student %d average: %.2f\n\n", i, average);
            sum = 0;
        }
        // Write your program here
        // Hint: Use nested loops to read grades for each student/subject and calculate average
        

        // format output
        // System.out.printf("Student %d average: %.2f\n\n", student, average);
    }
}

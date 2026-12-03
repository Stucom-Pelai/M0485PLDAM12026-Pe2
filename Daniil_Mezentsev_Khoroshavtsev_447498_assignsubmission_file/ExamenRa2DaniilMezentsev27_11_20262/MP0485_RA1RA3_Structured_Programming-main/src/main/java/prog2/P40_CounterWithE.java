package main.java.prog2;

/**
 * <b>Content</b> flow control, for nested loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P40_CounterWithE.png">
 */
public class P40_CounterWithE {

    public static void main(String[] args) {
        // Write your program here
        // Hint: Print numbers that contain the digit 'e' or match a pattern
        for (int i=0; i <= 9999; i++){
            String s = String.format("%04d", i);
            System.out.println(s.replace('3', 'E'));
        }
    }
}

package main.java.prog2;

/**
 * <b>Content</b> flow control, for nested loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P37_MultiplicationTables.png">
 */
public class P37_MultiplicationTables {

    public static void main(String[] args) {
        final String LINES = "----------------------------";        
         // Write your program here
         // Hint: Use nested for loops to print multiplication table (1-10)
        System.out.println();System.out.println();
        for(int i = 1; i < 11; i++){
            System.out.println("Multiplication Table of "+i);
            System.out.println(LINES);
            for(int i2 = 1; i2 < 11; i2++){
                System.out.println(i + " x "+i2+" = "+ (i * i2));
            }
        }
        System.out.println();
        
    }
}

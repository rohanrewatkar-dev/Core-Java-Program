package practice_java;

public class Exceptionalhandling {
    public static void main(String[] args) {

        int x = 10;
        int y = 0;

        try {
            int result = x / y;
            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }

        System.out.println("Program continues...");
    }
}
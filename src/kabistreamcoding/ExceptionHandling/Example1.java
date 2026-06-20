package kabistreamcoding.ExceptionHandling;

public class Example1 {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        // multiple catch block
        try {
            int c = a / b; // This will throw ArithmeticException
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }






    }
}

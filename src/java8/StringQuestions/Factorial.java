package java8.StringQuestions;

public class Factorial {
    public static void main(String[] args) {

        int num = 5;      // Default value
        int fact = 1;

        for (int i = 1; i <= num; i++) {
            fact = fact * i;
        }

        System.out.println("Factorial of " + num + " = " + fact);
    }
}

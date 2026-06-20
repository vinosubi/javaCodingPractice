package kabistreamcoding.ExceptionHandling;

import java.io.FileReader;
import java.io.IOException;

public class ThrowsExample {

    static void checkAge(int age) throws Exception {
        if (age < 18) {
            throw new Exception("Age must be 18 or above");
        }

        System.out.println("Valid age");
    }

    public static void main(String[] args) {

        try {
            checkAge(19);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}

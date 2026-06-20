package java8.streamApI.ReduceMethod;

import java.util.Arrays;
import java.util.List;

// reduce() takes many values and combines them into one final value.
public class ReduceMethodExample1 {
    public static void main(String[] args) {

        // Suppose numbers are:
        // 1 2 3 4 5
        //If you add all numbers:
        // 1 + 2 + 3 + 4 + 5 = 15


        // Synatx
        // reduce(initialValue, (a, b) -> operation)

        List<Integer> numbers = Arrays.asList(1,2,3,4,5);
        int sum = numbers.stream()
                .reduce(0, (a, b) -> a + b);
        System.out.println(sum);


    }
}

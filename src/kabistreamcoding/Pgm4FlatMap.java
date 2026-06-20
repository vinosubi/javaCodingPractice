package kabistreamcoding;

import java.util.Arrays;
import java.util.List;

public class Pgm4FlatMap {
    public static void main(String[] args) {

        List<List<Integer>> numbers = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5, 6)
        );

        numbers.stream()
                .map(list -> list.stream())
                .forEach(System.out::println); // prints streams, not values


        numbers.stream()
                .flatMap(list -> list.stream())
                .forEach(System.out::println);

    }
}

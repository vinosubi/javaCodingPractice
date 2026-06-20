package kabistreamcoding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Pgm1 {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1,2,3,4,5);

                list.stream()
                .filter(i -> i % 2 == 0)
                        .forEach(System.out::println);




    }
}

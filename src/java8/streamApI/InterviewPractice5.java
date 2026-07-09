package java8.streamApI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class InterviewPractice5 {

    public static void main(String[] args) {

        // merge two list  and remove duplicate using stream
        System.out.println(" merge two list  and remove duplicate using stream ");

        List<String> list1 = Arrays.asList("A", "B", "C");
        List<String> list2 = Arrays.asList("B", "C", "D", "E");
        List<String> mergedList = Stream.concat(list1.stream(), list2.stream())
                .distinct()
                .collect(Collectors.toList());
        System.out.println(mergedList);
        // Output : [A, B, C, D, E]


        System.out.println("********************************");
        System.out.println();

        // sort the characters of a string in ascending order using Java 8 Streams
        System.out.println("sort the characters of a string in ascending order using Java 8 Streams");
        String str = "developer";
        String sorted = str.chars()
                .sorted()
                .mapToObj(c -> (char) c)   // Stream<Character>
                .map(String::valueOf)      // Stream<String>
                .collect(Collectors.joining());

        System.out.println(sorted);


    }
}

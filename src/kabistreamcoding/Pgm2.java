package kabistreamcoding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Pgm2 {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Ram", "John", "Alex", "Ahamed");


        // Type 1

        List<String> a = names.stream()
                .filter(name -> name.startsWith("A"))
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println(a +  "Printing List");

        for(String b : a){
            System.out.println(b + " using for loop");
        }

        // Type 2 using method reference

        names.stream()
                .filter(name -> name.startsWith("A"))
                .map(String::toUpperCase)
                .forEach(System.out::println);


        // Type 3 using lambda
        names.stream()
                .filter(name -> name.startsWith("A"))
                .map(String::toUpperCase)
                .forEach(e-> System.out.println(e));

    }
}

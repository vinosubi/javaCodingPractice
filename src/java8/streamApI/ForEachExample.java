package java8.streamApI;

import java.util.HashMap;
import java.util.Map;

public class ForEachExample {
    public static void main(String[] args) {

        // | Method                     | Functional Interface | Parameters |
        //| ------------------              | --------------------          | ----------        |
        //| `Stream.forEach()`    | `Consumer<T>`       |  1                |
        //| `Map.forEach()`        | `BiConsumer<K,V>` |  2                |

        // 1. Stream.forEach() syntax
        //
        //Takes a Consumer<T> → only one parameter

        // stream.forEach(element -> {
        //
        //});

        Map<String, Integer> hashmap = new HashMap<>();

        hashmap.put("Java", 2);
        hashmap.put("Python", 1);
        hashmap.put("C++", 3);

        hashmap.entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .forEach(entry -> {
                    System.out.println(
                            entry.getKey() + " = " + entry.getValue()
                    );
                });

        // Java = 2
        // C++ = 3


        // 2. Map.forEach() syntax
        //
        // Takes a BiConsumer<K,V> → two parameters

        // map.forEach((key, value) -> {
        //
        //});

        Map<String, Double> result4 = new HashMap<>();

        result4.put("IT", 55000.0);
        result4.put("HR", 40000.0);
        result4.put("Admin", 30000.0);

        result4.forEach((k, v) -> {
            System.out.println(k + " : " + v);
        });
    }
}

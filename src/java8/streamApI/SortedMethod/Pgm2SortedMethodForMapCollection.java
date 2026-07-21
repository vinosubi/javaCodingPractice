package java8.streamApI.SortedMethod;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Pgm2SortedMethodForMapCollection {
    public static void main(String[] args)
    {


        // 1. Sort Map by Key (Ascending & Descending)
        System.out.println("1. Sort Map by Key (Ascending & Descending)");
        Map<Integer, String> map = new HashMap<>();
        map.put(3, "C");
        map.put(1, "A");
        map.put(2, "B");



        System.out.println("Sort by Key Asc:");
        map.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.println(e.getKey() + " " + e.getValue()));

        System.out.println("Sort by Key Desc:");
        map.entrySet().stream()
                .sorted(Map.Entry.comparingByKey(Comparator.reverseOrder()))
                .forEach(e -> System.out.println(e.getKey() + " " + e.getValue()));


        System.out.println();
        System.out.println("-------------------------------");

        // 2. Sort Map by Value (Ascending & Descending)
        System.out.println("2. Sort Map by Value (Ascending & Descending)");
        Map<Integer, String> map1 = new HashMap<>();
        map.put(1, "Banana");
        map.put(2, "Apple");
        map.put(3, "Mango");

        System.out.println("Sort by Value Asc:");
        map1.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(e -> System.out.println(e.getKey() + " " + e.getValue()));

        System.out.println("Sort by Value Desc:");
        map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .forEach(e -> System.out.println(e.getKey() + " " + e.getValue()));


        System.out.println();
        System.out.println("-------------------------------");

        // 3. Sort Map with Object Values (by field)
        System.out.println("3. Sort Map with Object Values (by field)");

        Map<Integer, Employee> map2 = new HashMap<>();

        map2.put(1, new Employee(1, "Vinoth", 30000));
        map2.put(2, new Employee(2, "Kumar", 40000));
        map2.put(3, new Employee(3, "Ravi", 35000));

        System.out.println("Sort by Salary Asc:");
        map2.entrySet().stream()
                .sorted(Comparator.comparing(e -> e.getValue().salary))
                .forEach(e -> System.out.println(e.getKey() + " " + e.getValue().name + " " + e.getValue().salary));

        System.out.println("Sort by Salary Desc:");
        map2.entrySet().stream()
                .sorted(Comparator.comparing((Map.Entry<Integer, Employee> e) -> e.getValue().salary)
                        .reversed())
                .forEach(e -> System.out.println(e.getKey() + " " + e.getValue().name + " " + e.getValue().salary));


        map2.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.comparing(Employee::getSalary).reversed()))
                .forEach(e->
                {
                    System.out.println(e.getKey() + " " + e.getValue());
                });

    }
}



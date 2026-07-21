package java8.streamApI;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class InterviewPractice1 {
    public static void main(String[] args) {

        // Example 1 : Filter even numbers and square them using Streams
        System.out.println("Example 1 : Filter even numbers and square them using Streams");
        List<Integer> listData = Arrays.asList(1, 2, 3, 4);
        listData.stream()
                .filter(n -> n % 2 ==0)
                .map(n -> n * n)
                .forEach(System.out::println);
        // Output : 4
        //         16


        System.out.println();

        // Example 2 : Count the frequency of characters in a string using Streams
        System.out.println("Example 2 : Count the frequency of characters in a string using Streams");
        String inputData2 = "Hello";
        inputData2.chars().mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(ch -> ch, LinkedHashMap
                        ::new, Collectors.counting()))
                .entrySet()
                .stream()
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
        // Output :
        //          H: 1
        //          e: 1
        //          l: 2
        //          o: 1


        System.out.println();

        // Example 3 : Find the first non-repeated character in a string using Streams
        System.out.println("Example 3 : Find the first non-repeated character in a string using Streams");
        String inputData3 = "java";


        inputData3.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(
                        ch -> ch,
                        LinkedHashMap::new,
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue()  == 1)
                .findFirst()
                .ifPresent(entry -> System.out.println("First non-repeated character: " + entry.getKey()));

        //output : First non-repeated character: v

        System.out.println();

        // Example 4 : Find the second highest salary from a list of EmployeeObj using Streams
        System.out.println("Example 4 : Find the second highest salary from a list of EmployeeObj using Streams");
        List<EmployeeObj> employeeList = EmployeeData.getEmployeeObjs();
        employeeList.stream().collect(Collectors.groupingBy(emp ->emp.getSalary()))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey(Comparator.reverseOrder()))
                .skip(1)
                .findFirst()
                .ifPresent(entry -> {
                    System.out.println("Second highest salary: " + entry.getKey());
                    System.out.println("Employees with second highest salary: " + entry.getValue());
                });

        employeeList.stream()
                        .sorted(Comparator.comparing(EmployeeObj::getSalary).reversed())
                        .map(e->e.getSalary())
                        .distinct()
                        .skip(1)
                       .findFirst()
                       .ifPresent(e-> System.out.println("Employees with second highest salary using List:" + e));


        System.out.println();

        // Example 5 : Find duplicate numbers in a list using Streams
        System.out.println("Example 5 : Find duplicate numbers in a list using Streams");
        List<Integer> numbersDuplicate = Arrays.asList(2, 3, 4, 4, 6, 7, 8, 7);

        numbersDuplicate.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() >1)
                .map(Map.Entry::getKey)
                .forEach(n -> System.out.println("Duplicate number: " + n));
        // Output :
        //          Duplicate number: 4
        //          Duplicate number: 7

        System.out.println();


        // Example  6 : Merge two lists using Streams
        System.out.println("Example  6 : Merge two lists using Streams");
        List<Integer> list1 = Arrays.asList(1, 2, 3);
        List<Integer> list2 = Arrays.asList(3, 4, 5);
        List<Integer> result = Stream.concat(list1.stream(), list2.stream())
                .distinct()
                .collect(Collectors.toList());
        System.out.println(result);
        //output : [1, 2, 3, 4, 5]

        // or  using FlatMap
        List<Integer> result2 = Stream.of(list1, list2)
                .flatMap(List::stream)
                .distinct()
                .collect(Collectors.toList());
        System.out.println(result2);
        // Output : [1, 2, 3, 4, 5]

    }
}

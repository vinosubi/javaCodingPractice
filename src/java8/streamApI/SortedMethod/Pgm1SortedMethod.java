package java8.streamApI.SortedMethod;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Pgm1SortedMethod {
    public static void main(String[] args) {

        // 1. Array of Numbers (int[])
        System.out.println("1. Array of Numbers (int[])");
        int[] arr = {5, 2, 9, 1};
        System.out.println("Ascending:");
        Arrays.stream(arr)
                .sorted()
                .forEach(System.out::println);

        System.out.println("Descending:");
        Arrays.stream(arr)
                .boxed()
                .sorted((a, b) -> b - a)
                .forEach(System.out::println);

        //Primitive streams (IntStream) = only default sorting.
        //Object streams (Stream<Integer>) = custom sorting is possible.

 // boxed() converts a primitive stream into an object stream
// int → Integer
//IntStream → Stream<Integer>

        System.out.println();
        System.out.println("-------------------------------");

        // 2. List of Numbers (List<Integer>)
        System.out.println("2. List of Numbers (List<Integer>)");
        List<Integer> list = Arrays.asList(5, 2, 9, 1);

        System.out.println("Ascending:");
        list.stream()
                .sorted()
                .forEach(System.out::println);

        System.out.println("Descending:");
        list.stream()
                .sorted((a, b) -> b - a)
                .forEach(System.out::println);

        System.out.println();
        System.out.println("-------------------------------");

        // 3. List of Strings (List<String>)
        System.out.println("3. List of Strings (List<String>)");
        List<String> names = Arrays.asList("Banana", "Apple", "Mango");

        System.out.println("Ascending:");
        names.stream()
                .sorted()
                .forEach(System.out::println);

        System.out.println("Descending:");
        names.stream()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);


        System.out.println();
        System.out.println("-------------------------------");

        // 4. List of Objects (Employee)
        System.out.println("4. List of Objects (Employee)");
        List<Employee> list2 = Arrays.asList(
                new Employee(1, "Vinoth", 30000),
                new Employee(2, "Kumar", 40000),
                new Employee(3, "Ravi", 35000)
        );

        System.out.println("Ascending (by salary):");
        list2.stream()
                .sorted(Comparator.comparing(e -> e.salary))
                .forEach(e -> System.out.println(e.name + " " + e.salary));

        System.out.println("Descending (by salary):");
        list2.stream()
                .sorted(Comparator.comparing((Employee e) -> e.salary).reversed())
                .forEach(e -> System.out.println(e.name + " " + e.salary));


    }
}


class Employee {
    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
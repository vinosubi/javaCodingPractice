package kabistreamcoding;

import java.util.*;

public class Pgm3Sorted {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(5, 2, 8, 1, 3);
        // List<Integer> list1  = List.of(5, 2, 8, 1, 3);


        System.out.println("printing Integer Array values in ascending order");
        list.stream()
                .sorted()
                .forEach(System.out::println);


        System.out.println();


        System.out.println("printing Integer Array values in desc order");
        list.stream()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);

        System.out.println();

        System.out.println("printing Integer Array values in desc order in custom ");
        list.stream()
                .sorted((a, b) -> b - a)
                .forEach(System.out::println);

        System.out.println();

        System.out.println("printing String Array values in Asc  order");
        List<String> names = Arrays.asList("Ram", "John", "Alex");
        names.stream()
                .sorted()
                .forEach(System.out::println);

        System.out.println();

        System.out.println("printing String Array values in Desc  order");
        List<String> names1 = Arrays.asList("Ram", "John", "Alex");
        names1.stream()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);

//        List<Employee> list4 = new ArrayList<>();
//        list4.add(new Employee(1, "Alice", 50000));
//        list4.add(new Employee(2, "Bob", 70000));

        List<Employee> list3 = Arrays.asList(
                new Employee(1, "Alice", 50000),
                new Employee(2, "Bob", 70000),
                new Employee(3, "Charlie", 40000),
                new Employee(4, "David", 60000),
                new Employee(5, "Kabi", 70000),
                new Employee(6, "Mani", 50000)
        );

        System.out.println("Sorting  Employee based on Salary using method reference");
        list3.stream()
                .sorted(Comparator.comparingInt(Employee::getSalary))
                .forEach(System.out::println);

        System.out.println();

        System.out.println("Sorting  Employee based on Salary using lambda");
        list3.stream()
                .sorted(Comparator.comparingInt(e-> e.getSalary()))
                .forEach(System.out::println);

        System.out.println("Sorting  Employee based on emp name using lambda");
        list3.stream()
                .sorted(Comparator.comparing(e-> e.getName()))
                .forEach(System.out::println);


        System.out.println();

        System.out.println("Limit Intermediate Method:");
        list3.stream()
                .limit(5)
                .forEach(System.out::println);

        System.out.println();

        System.out.println("Skip Intermediate Method:");
        list3.stream()
                .skip(2)
                .forEach(System.out::println);

       Optional<Integer> maxSalary =  list3.stream()
                .max(Comparator.comparingInt(Employee::getSalary))
                .map(Employee::getSalary);
        System.out.println(maxSalary.get() + " is the maximum salary among the employees");


        Optional<Employee> maxSalaryEmp =  list3.stream()
                .max(Comparator.comparingInt(Employee::getSalary));
        System.out.println(maxSalaryEmp.get() + " is the employee with the maximum salary among the employees");

        
        int maxSalaryUsingMapToInt = list3.stream()
                .mapToInt(Employee::getSalary)
                .max()
                .orElseThrow(() -> new NoSuchElementException("No Element Found"));
        System.out.println(maxSalaryUsingMapToInt + " is the maximum salary using mapToInt");


        List<Integer> numbers = Arrays.asList(10, 20, 5, 30);
        Optional<Integer> max = numbers.stream()
                .max(Integer::compareTo);
    }
}


class Employee {
    int id;
    String name;
    int salary;

    // Constructor
    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    // toString() for easy printing
    @Override
    public String toString() {
        return id + " " + name + " " + salary;
    }
}
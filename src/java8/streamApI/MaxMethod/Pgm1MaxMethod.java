package java8.streamApI.MaxMethod;


import java.util.*;

public class Pgm1MaxMethod {

    public static void main(String[] args) {

       // max() using Array of Numbers
        int[] arr = {10, 45, 67, 23, 89, 12};
        int max = Arrays.stream(arr)
                .max()
                .getAsInt();
        System.out.println("Max Number : " + max);

        // max() using Array of Strings
        String[] names = {"Vinoth", "Kumar", "Anu", "Zara", "Bala"};
        String maxStringArray = Arrays.stream(names)
                .max(String::compareTo)
                .get();
        System.out.println("Max String : " + maxStringArray);

        // max() using List of Numbers
        List<Integer> list = Arrays.asList(15, 99, 45, 67, 12);
        int maxMethodUsingListOfIntegers = list.stream()
                .max(Integer::compareTo)
                .get();
        System.out.println("Max Number : " + maxMethodUsingListOfIntegers);

        // why array of integers not having parameter in Max method.
        // list of integers contains present parameter in max method

        // The reason is:
        //
        //int[] uses IntStream
        //List<Integer> uses Stream<Integer>
        //
        //Both streams have different max() methods.
        // IntStream already knows it contains primitive int values.
        //
        //So Java internally knows how to compare numbers.
        //
        //That is why no Comparator parameter is needed.

        List<Employee1> list3 = Arrays.asList(
                new Employee1(1, "Alice", 50000),
                new Employee1(2, "Bob", 70000),
                new Employee1(3, "Charlie", 40000),
                new Employee1(4, "David", 60000),
                new Employee1(5, "Kabi", 70000),
                new Employee1(6, "Mani", 50000)
        );

        Optional<Integer> maxSalary =  list3.stream()
                .max(Comparator.comparingInt(Employee1::getSalary))
                .map(Employee1::getSalary);
        System.out.println(maxSalary.get() + " is the maximum salary among the employees");


        Optional<Employee1> maxSalaryEmp =  list3.stream()
                .max(Comparator.comparingInt(Employee1::getSalary));
        System.out.println(maxSalaryEmp.get() + " is the employee with the maximum salary among the employees");


        int maxSalaryUsingMapToInt = list3.stream()
                .mapToInt(Employee1::getSalary)
                .max()
                .orElseThrow(() -> new NoSuchElementException("No Element Found"));
        System.out.println(maxSalaryUsingMapToInt + " is the maximum salary using mapToInt");

        Optional<Integer> max2 = list3.stream()
                .map(Employee1::getSalary)
                .max(Integer::compare);
        System.out.println(max2 + " is the maximum salary using max method 1");

        Optional<Employee1> max3 =  list3.stream()
                .max(Comparator.comparingInt(Employee1::getSalary));
        System.out.println(max3 + " is the maximum salary using max method 2");


        List<Integer> numbers = Arrays.asList(10, 20, 5, 30);
        Optional<Integer> max1 = numbers.stream()
                .max(Integer::compareTo);
        System.out.println(max1.get() + " is the maximum number in the list");


        // Example of max() with no parameters on primitive streams
        List<Integer> numbers2 = Arrays.asList(10, 20, 5, 30);
        int maxPrimitive = numbers2.stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElseThrow(() -> new NoSuchElementException("No Element Found"));
        System.out.println(maxPrimitive + " is the maximum number using primitive max() (no parameters)");

    }
}

class Employee1 {
    int id;
    String name;
    int salary;

    // Constructor
    Employee1(int id, String name, int salary) {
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

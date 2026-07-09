package java8.streamApI.MapEntryMethods;

import java.util.*;
import java.util.stream.Collectors;

//getKey() → department name
//getValue() → total salary
//comparingByKey() → sort by department
//comparingByKey(Comparator.reverseOrder()) → reverse sort
//comparingByValue() → sort by salary
//comparingByValue(Comparator) → reverse sort

// Primitive wrapper/String (Comparable)
//        ↓
//Comparator.reverseOrder()

//Custom Object
//        ↓
//Comparator.comparing(...).reversed()


//max() → highest value entry
//min() → lowest value entry

public class Pgm1MapEntryMethods {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Vinoth", 25, 30000, "Male", "IT", "Chennai", 2020),
                new Employee(2, "Kumar", 28, 40000, "Male", "HR", "Salem", 2019),
                new Employee(3, "Anu", 26, 35000, "Female", "IT", "Chennai", 2021)
        );

        // Converting from List to Map
        Map<Integer, Employee> empMap =
                employees.stream()
                        .collect(Collectors.toMap(
                                e -> e.getId(),   // key (just example)
                                e -> e               // value
                        ));

        // 1. Basic version (Key + Value)
        // Collectors.toMap(keyMapper,valueMapper)

        // 2. With Merge Function
        // Collectors.toMap(keyMapper, valueMapper, mergeFunction)


        System.out.println("-----------------------------");
        System.out.println("Using entrySet() + for-each loop");
        for (Map.Entry<Integer, Employee> entry : empMap.entrySet()) {

            System.out.println(entry.getKey());
            System.out.println(entry.getValue());
        }

        System.out.println("-----------------------------");
        System.out.println("Using keySet() - Only keys");
        for (Integer key : empMap.keySet()) {
            System.out.println(key);
        }

        System.out.println("-----------------------------");
        System.out.println("Using values() - Only values");
        for (Employee emp : empMap.values()) {
            System.out.println(emp);
        }

        // Get Both Key and Value using entrySet()
         //getKey() and getValue()
        System.out.println("-----------------------------");
        System.out.println("Using entrySet() to access key-value pairs:");
        empMap.entrySet()
                .stream()
                .forEach(entry -> {
                    System.out.println("Key: " + entry.getKey());
                    System.out.println("Value: " + entry.getValue());
                });

        System.out.println("-----------------------------");
        System.out.println("Using forEach on the Map:");
        empMap.forEach(
                (key, value) -> {
                    System.out.println("Key: " + key + ", Value: " + value);
                } );


      //  Using Stream - get keys
        empMap.keySet()
                .stream()
                .forEach(System.out::println);

        //  Using Stream - Get Values
        empMap.values()
                .stream()
                .map(Employee::getName)
                .forEach(System.out::println);


        // Filter even numbers and return their squares using Streams
        List<Integer> listData = Arrays.asList(1, 2, 3, 4);
        listData.stream()
                .filter(n -> n % 2 ==0)
                        .map(n -> n * n)
                                .forEach(System.out::println);

        // Output:


        System.out.println("-----------------------------");
        System.out.println("Using forEach on the Map directly:");
        empMap.forEach( (k,v) -> {
            System.out.println("Key: " + k);
            System.out.println("Value: " + v);
        });

        // comparingByKey() (Ascending order)
        System.out.println("-----------------------------");
        System.out.println("Sorting in ascending order using comparingByKey()");
        empMap.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> {
                    System.out.println(entry.getKey() + " -> " + entry.getValue().getName());
                });

        //  comparingByKey(Comparator.reverseOrder()) (Descending)
        System.out.println("-----------------------------");
        System.out.println("Sorting in reverse order using comparingByKey(Comparator.reverseOrder())");
        empMap.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey(Comparator.reverseOrder()))
                .forEach(entry -> {
                    System.out.println(entry.getKey() + " -> " + entry.getValue().getName());
                });

    //      comparingByValue() → sorts based on value (Employee) using natural order
   //     comparingByValue(Comparator) → sorts using custom logic (like salary, age, etc.)

        // comparingByValue(Comparator)  Example: Sort by Salary (Ascending)
        System.out.println("-----------------------------");
        System.out.println("Sorting by salary in ascending order using comparingByValue(Comparator)");

        empMap.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(
                        Comparator.comparing(Employee::getSalary)
                ))
                .forEach(entry -> {
                    System.out.println(entry.getKey() + " -> " +
                            entry.getValue().getName() + " : " +
                            entry.getValue().getSalary());
                });

        // comparingByValue(Comparator)  Example: Sort by Salary (Descending)
        System.out.println("-----------------------------");


        System.out.println("Sorting by salary in descending order using comparingByValue(Comparator.reverseOrder())");

        empMap.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(
                        Comparator.comparing(Employee::getSalary).reversed()
                ))
                .forEach(entry -> {
                    System.out.println(entry.getKey() + " -> " +
                            entry.getValue().getName() + " : " +
                            entry.getValue().getSalary());
                });

        //Custom Logic (Sort by Name)
        System.out.println("-----------------------------");
        System.out.println("Sorting by name in ascending order using comparingByValue(Comparator.comparing(Employee::getName))");
        empMap.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(
                        Comparator.comparing(Employee::getName)
                ))
                .forEach(entry -> {
                    System.out.println(entry.getValue().getName());
                });

        // Multi-level Sorting  → Sort by Department → then Salary
        System.out.println("-----------------------------");
        System.out.println("Multi-level sorting by department and then salary");
        empMap.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(
                        Comparator.comparing(Employee::getDeptName)
                                .thenComparing(Employee::getSalary)
                ))
                .forEach(entry -> {
                    Employee e = entry.getValue();
                    System.out.println(e.getDeptName() + " - " + e.getName() + " - " + e.getSalary());
                });

         // Max Salary Employee  We use max() with Comparator on value (Employee)
        System.out.println("-----------------------------");
        System.out.println("Finding the employee with the maximum salary using max()");

        Optional<Map.Entry<Integer, Employee>> maxSalaryEmp =
                empMap.entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue(
                                Comparator.comparing(Employee::getSalary)
                        ));

        maxSalaryEmp.ifPresent(entry -> {
            System.out.println("Max Salary Employee:");
            System.out.println(entry.getKey() + " -> " +
                    entry.getValue().getName() + " : " +
                    entry.getValue().getSalary());
        });

        // Min Salary Employee
        System.out.println("-----------------------------");
        System.out.println("Finding the employee with the minimum salary using min()");

        Optional<Map.Entry<Integer, Employee>> minSalaryEmp =
                empMap.entrySet()
                        .stream()
                        .min(Map.Entry.comparingByValue(
                                Comparator.comparing(Employee::getSalary)
                        ));

        minSalaryEmp.ifPresent(entry -> {
            System.out.println("Min Salary Employee:");
            System.out.println(entry.getKey() + " -> " +
                    entry.getValue().getName() + " : " +
                    entry.getValue().getSalary());
        });

        // Short Version
        System.out.println("-----------------------------");
        System.out.println("Finding the employee with the maximum salary using max() directly on from List  values not map values");
        // Directly from values (no need entrySet)
        employees.stream()
                .max(Comparator.comparing(Employee::getSalary))
                .ifPresent(e -> System.out.println("Max: " + e.getName()));

        employees.stream()
                .min(Comparator.comparing(Employee::getSalary))
                .ifPresent(e -> System.out.println("Min: " + e.getName()));

    }
}


class Employee {
    private int id;
    private String name;
    private int age;
    private long salary;
    private String gender;
    private String deptName;
    private String city;
    private int yearOfJoining;

    public Employee(int id, String name, int age, long salary, String gender,
                    String deptName, String city, int yearOfJoining) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.gender = gender;
        this.deptName = deptName;
        this.city = city;
        this.yearOfJoining = yearOfJoining;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public long getSalary() {
        return salary;
    }

    public void setSalary(long salary) {
        this.salary = salary;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getYearOfJoining() {
        return yearOfJoining;
    }

    public void setYearOfJoining(int yearOfJoining) {
        this.yearOfJoining = yearOfJoining;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                ", gender='" + gender + '\'' +
                ", deptName='" + deptName + '\'' +
                ", city='" + city + '\'' +
                ", yearOfJoining=" + yearOfJoining +
                '}';
    }
}
package java8.streamApI;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {

    public static void main(String[] args) {


        List<Employee> employees = Arrays.asList(
                new Employee("Vinoth", "IT", 50000),
                new Employee("Kumar", "IT", 70000),
                new Employee("Anu", "HR", 40000),
                new Employee("Priya", "HR", 60000)
        );

        employees.stream().map(Employee::getSalary)
                .max(Integer::compare)
                .ifPresent(maxSalary -> System.out.println("Maximum Salary: " + maxSalary));

    }
}

class Employee {
    String name;
    String department;
    int salary;

    Employee(String name, String department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " - " + salary;
    }
}

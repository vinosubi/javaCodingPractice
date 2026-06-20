package java8.streamApI;

import java.util.*;
import java.util.stream.Collectors;

public class InterviewPractice4 {
    public static void main(String[] args) {

        List<EmployeeBasic3> employees = Arrays.asList(
                new EmployeeBasic3(1, "Vinoth", 25, 35000, "Male", "IT", "Chennai", 2020),
                new EmployeeBasic3(2, "Anitha", 28, 45000, "Female", "HR", "Bangalore", 2019),
                new EmployeeBasic3(3, "Karthik", 30, 55000, "Male", "Finance", "Hyderabad", 2018),
                new EmployeeBasic3(4, "Priya", 27, 40000, "Female", "IT", "Pune", 2021),
                new EmployeeBasic3(5, "Arun", 35, 75000, "Male", "Admin", "Mumbai", 2015),
                new EmployeeBasic3(6, "Sneha", 29, 50000, "Female", "Testing", "Chennai", 2017),
                new EmployeeBasic3(7, "Rahul", 32, 65000, "Male", "IT", "Delhi", 2016),
                new EmployeeBasic3(8, "Divya", 26, 38000, "Female", "Support", "Coimbatore", 2022),
                new EmployeeBasic3(9, "Suresh", 31, 60000, "Male", "Finance", "Bangalore", 2014),
                new EmployeeBasic3(10, "Meena", 24, 32000, "Female", "HR", "Madurai", 2023),
                new EmployeeBasic3(11, "Lokesh", 29, 52000, "Male", "Testing", "Hyderabad", 2019),
                new EmployeeBasic3(12, "Keerthi", 33, 70000, "Female", "Management", "Chennai", 2013),
                new EmployeeBasic3(13, "Vignesh", 27, 41000, "Male", "Support", "Salem", 2021),
                new EmployeeBasic3(14, "Pooja", 30, 58000, "Female", "IT", "Mumbai", 2018),
                new EmployeeBasic3(15, "Naveen", 34, 80000, "Male", "Management", "Bangalore", 2012)
        );


        //  Group the Employees by city
        System.out.println("Group the Employees by age");
        Map<String, List<EmployeeBasic3>> result1 =  employees.stream()
                                                                                    .collect(Collectors.groupingBy(EmployeeBasic3::getCity));
        result1.forEach((k,v) -> {
            System.out.println("City : " + k);
            v.forEach(emp -> System.out.println("Employee : " + emp));
        });
        System.out.println("================= \n");

        // Group the Employees by age
        System.out.println("Group the Employees by age");
        Map<Integer, List<EmployeeBasic3>> result2 = employees.stream()
                                                                                                  .collect(Collectors.groupingBy(EmployeeBasic3::getAge));
        result2.forEach((k,v) -> {
            System.out.println("Age : " + k);
            v.forEach(emp -> System.out.println("Employee : " + emp));
        });
        System.out.println("================= \n");

        // Find the count of male and female employees present in the organization
        System.out.println("Find the count of male and female employees present in the organization");
        Map<String, Long> result3 =  employees.stream()
                .collect(Collectors.groupingBy(EmployeeBasic3::getGender, Collectors.counting()));
        result3.forEach((k,v) -> {
            System.out.println( k  + " -> Counts : " + v);
        });
        System.out.println("================= \n");

        //Print the names of all departments in the organization
        System.out.println("Print the names of all departments in the organization");
        List<String> departname = employees.stream().map(EmployeeBasic3::getDeptName)
                .distinct().collect(Collectors.toList());
        departname.forEach(System.out::println);
        System.out.println("================= \n");


        //Print employee details whose age is greater than 28
        System.out.println("Print employee details whose age is greater than 28");
        List<EmployeeBasic3> empGreaterThan28 = employees.stream().filter(e -> e.getAge() > 28)
                .collect(Collectors.toList());
        empGreaterThan28.forEach(emp -> System.out.println(emp));
        System.out.println("================= \n");

        // Find maximum age of employee
        System.out.println("Find maximum age of employee");
        Optional<EmployeeBasic3> maxAgeEmployee = employees.stream()
                .max(Comparator.comparing(EmployeeBasic3::getAge));
        System.out.println("Max Age of Employee : " + maxAgeEmployee.get());
        System.out.println("================= \n");


        //Print Average age of Male and Female Employees
        System.out.println("Print Average age of Male and Female Employees");
        Map<String, Double > averageAge = employees.stream()
                .collect(Collectors.groupingBy(EmployeeBasic3::getGender, Collectors.averagingInt(EmployeeBasic3::getAge)));
        averageAge.forEach((k,v) -> System.out.println(k + " : " + v));
        System.out.println("================= \n");

        // Print the number of employees in each department.
        System.out.println(" Print the number of employees in each department.");
        Map<String, Long> empCountByDepartmentWise = employees.stream()
                .collect(Collectors.groupingBy(EmployeeBasic3::getDeptName, Collectors.counting()));
        empCountByDepartmentWise.forEach((k,v) -> System.out.println(k + " : " + v));
        System.out.println("================= \n");


        // Find youngest female employee.
        System.out.println("Find youngest female employee.");
        Optional<EmployeeBasic3> youngestFemaleEmp = employees.stream()
                .filter(emp -> emp.getGender() == "Female")
                .min(Comparator.comparing(EmployeeBasic3::getAge));
        System.out.println("Youngest Female Employee : " + youngestFemaleEmp);
        System.out.println("================= \n");

        //Find the department name which has the highest number of employees.
        System.out.println("Find the department name which has the highest number of employees.");
        String highestEmpDept = employees.stream()
                .collect(Collectors.groupingBy(EmployeeBasic3::getDeptName, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No department");
        System.out.println("Highest Employee Department : " + highestEmpDept);
        System.out.println("================= \n");

        // Find if there any employees from HR Department.
        System.out.println("Find if there any employees from HR Department.");
        List<EmployeeBasic3> findAnyHRDept = employees.stream()
                .filter(emp -> emp.getDeptName() == "HR")
                .collect(Collectors.toList());
        findAnyHRDept.forEach(e -> System.out.println(e));
        System.out.println("================= \n");


        // Find the departments having more than 3 employees.
        System.out.println("Find the departments having more than 3 employees.");
        employees.stream()
                .collect(Collectors.groupingBy(EmployeeBasic3::getDeptName, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 3)
                .map(Map.Entry::getKey)
                .forEach(e -> System.out.println(e));
        System.out.println("================= \n");

        // Find Department names
        System.out.println("Find Department names");
        List<String> departments = employees.stream()
                .map(EmployeeBasic3::getDeptName)
                .distinct()
                .collect(Collectors.toList());
        departments.forEach(System.out::println);
        System.out.println("================= \n");

        //Find all employees who lives in ‘Bangalore’ city, sort them by their name and print the names of employees.
        System.out.println("Find all employees who lives in ‘Bangalore’ city, sort them by their name and print the names of employees.");

        List<String> employeeNameByBanglaore= employees.stream()
                .filter(e -> e.getCity().equals("Bangalore"))
                .sorted(Comparator.comparing(EmployeeBasic3::getName))
                .map(EmployeeBasic3::getName)
                .collect(Collectors.toList());
        employeeNameByBanglaore.forEach(names -> System.out.println(names));
        System.out.println("================= \n");

        //  Sorting a Stream by age and name fields.
        System.out.println("Sorting a Stream by age and name fields.");
        List<EmployeeBasic3DTO> sortByAgeandName = employees.stream()
                .sorted(Comparator.comparingInt(EmployeeBasic3::getAge)
                        .thenComparing(EmployeeBasic3::getName))
                .map(emp -> new EmployeeBasic3DTO(emp.getName(), emp.getAge()))
                .collect(Collectors.toList());
        sortByAgeandName.forEach(emp -> System.out.println(emp));
        System.out.println("================= \n");


        // Highest experienced employees in the organization.
        System.out.println("Highest experienced employees in the organization.");
         Optional<EmployeeBasic3> highestExpEmp  = employees.stream()
                .min(Comparator.comparingInt(EmployeeBasic3::getYearOfJoining));
        System.out.println("Highest experienced employees " + highestExpEmp.get());
        System.out.println("================= \n");

        // Print Average salary of each department.
        System.out.println("Print Average salary of each department.");
        Map<String, Double> result4 = employees.stream()
                .collect(
                        Collectors.groupingBy(
                                EmployeeBasic3::getDeptName,
                                Collectors.averagingLong(EmployeeBasic3::getSalary)
                        ));
        result4.forEach((k,v) -> System.out.println( k + " : " + v));
        System.out.println("================= \n");


        // Find Highest salary in the organization.
        System.out.println("Find Highest salary in the organization");
        Optional<EmployeeBasic3> result5 = employees.stream()
                .max(Comparator.comparingLong(EmployeeBasic3::getSalary));
        result5.ifPresent(System.out::println);
        System.out.println("================= \n");

        //  Find Second Highest salary in the organization.
        System.out.println(" Find Second Highest salary in the organization");
        employees.stream()
                .sorted(Comparator.comparingLong(EmployeeBasic3::getSalary).reversed())
                .distinct()
                .skip(1)
                .findFirst()
                .ifPresent(emp -> System.out.println(emp));
        System.out.println("================= \n");


        // Find highest paid salary in the organisation based on gender.
        System.out.println("Find highest paid salary in the organisation based on gender.");
       Map<String, Optional<EmployeeBasic3>> result6 =  employees.stream()
                .collect(Collectors.groupingBy(EmployeeBasic3::getGender, Collectors.maxBy(Comparator.comparingLong(EmployeeBasic3::getSalary))));
       result6.forEach((k,v) -> System.out.println(k + " : " + v));
       System.out.println("================= \n");


    // Sort the employees salary in each department in ascending order
        System.out.println("Sort the employees salary in each department in ascending order");
        employees.stream()
                .collect(Collectors.groupingBy(EmployeeBasic3::getDeptName))
                .forEach((k,v) -> {
                    System.out.println(k);
                    v.stream()
                            .sorted(Comparator.comparingLong(EmployeeBasic3::getSalary))
                            .forEach(emp -> System.out.println(emp));
                });


    }
}

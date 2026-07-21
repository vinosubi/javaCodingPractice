package java8.streamApI.groupByMethod;

import java.util.*;
import java.util.stream.Collectors;

public class Pgm1GroupByMethod {

    public static void main(String[] args) {
            String[] words = {"apple", "banana", "cherry", "date", "elderberry", "fig", "grape"};

           //List<String> wordList = Arrays.asList("apple", "banana", "cherry", "date", "elderberry", "fig", "grape");
           // String[] words1 = wordList.toArray(new String[0]);

            // Grouping words by their length
            Map<Integer, List<String>> groupedByLength = Arrays.stream(words)
                    .collect(Collectors.groupingBy(String::length));

            System.out.println("Words grouped by length:");
            groupedByLength.forEach((length, wordList) -> {
                System.out.println("Length: " + length);
                wordList.forEach(word -> System.out.println("  " + word));
            });

            // Output:
//        Words grouped by length:
//        Length: 3
//        fig
//        Length: 4
//        date
//        Length: 5
//        apple
//                grape
//        Length: 6
//        banana
//                cherry
//        Length: 10
//        elderberry

        System.out.println();
        System.out.println("-----------------------------");

            // Example 1 : Grouping Employees by Department
        List<Employee> list = Arrays.asList(
                new Employee(1, "Vinoth", "IT"),
                new Employee(2, "Kumar", "HR"),
                new Employee(3, "Ravi", "IT"),
                new Employee(4, "Sita", "HR"),
                new Employee(5, "Geeta", "Finance"),
                new Employee(6, "Ramesh", "Finance"),
                new Employee(7, "Suresh", "IT")
        );
        Map<String, List<Employee>> result =
                list.stream().collect(Collectors.groupingBy(e -> e.department));
        System.out.println(result);

        //  Output : {HR=[Kumar, Sita], IT=[Vinoth, Ravi, Suresh], Finance=[Geeta, Ramesh]}

        System.out.println();
        System.out.println("-----------------------------");


         // Example 2 : Grouping Strings by Length
        List<String> list1 = Arrays.asList("java", "is", "fun", "code");
        Map<Integer, List<String>> result1 =
                list1.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(result1);

        System.out.println();
        System.out.println("-----------------------------");
        // Output : {2=[is], 3=[fun], 4=[java, code]}


        // Example 3 : Grouping Integers by Even and Odd
        List<Integer> list0 = Arrays.asList(1,2,3,4,5,6);
        Map<String, List<Integer>> result0 =
                list0.stream().collect(Collectors.groupingBy(
                n -> n % 2 == 0 ? "Even" : "Odd"
        ));
        System.out.println(result0);

        // Output : {Odd=[1, 3, 5], Even=[2, 4, 6]}

        System.out.println();
        System.out.println("-----------------------------");

         // Example 4 : Group Words by First Character
        List<String> words1  =   Arrays.asList("Apple","Ant","Ball","Bat","Cat","Car","Dog");

        Map<Character, List<String>> result2 =
                words1.stream().collect(Collectors.groupingBy(s -> s.charAt(0)));
        System.out.println(result2);
        // Output : {a=[apple], b=[banana], c=[cherry], d=[date], e=[elderberry], f=[fig], g=[grape]}

        System.out.println();
        System.out.println("-----------------------------");

         // Example 5 : Employees by Department → TreeMap (sorted keys)
        List<Employee> list2 = Arrays.asList(
                new Employee(1, "Vinoth", "IT"),
                new Employee(2, "Kumar", "HR"),
                new Employee(3, "Ravi", "IT"));

        Map<String, List<Employee>> map =
                list2.stream().collect(Collectors.groupingBy(
                        e -> e.department,
                        TreeMap::new,
                        Collectors.toList()
                ));
        System.out.println(map);

        // Example 6 : Strings by Length → LinkedHashMap (insertion order)

        System.out.println();
        System.out.println("-----------------------------");
        List<String> list3 = Arrays.asList("java", "is", "fun", "code");


        Map<Integer, List<String>> map3 =
                list3.stream().collect(Collectors.groupingBy(
                        String::length,
                        LinkedHashMap::new,
                        Collectors.toList()
                ));
        System.out.println(map3);

        // Example 7 : Collectors.toSet() (removes duplicates)
        System.out.println();
        System.out.println("-----------------------------");

        List<String> list4 = Arrays.asList("java", "is", "fun", "java", "fun");
        Set<String> result4 =
                list4.stream().collect(Collectors.toSet());
        System.out.println(result4);

        List<Employee> list5 = Arrays.asList(
                new Employee(1, "Vinoth", "IT"),
                new Employee(2, "Kumar", "HR"),
                new Employee(3, "Ravi", "IT"));

        Map<String, Set<Employee>> map5 =
                list5.stream().collect(Collectors.groupingBy(
                        e -> e.department,
                        Collectors.toSet()
                ));
        System.out.println(map5);

        // Example 8 : Count employees per department - Collectors.counting()
        Map<String, Long> result5 =
                list5.stream().collect(Collectors.groupingBy(
                        e -> e.department,
                        Collectors.counting()
                ));
        System.out.println(result5);
        // {HR=1, IT=2}

        //  Example 9 : Sum of all employee salaries
        System.out.println();
        System.out.println("-----------------------------");

        List<Employee2> list6 = Arrays.asList(
                new Employee2(1, "Vinoth", "IT", 30000),
                new Employee2(2, "Kumar", "HR", 20000),
                new Employee2(3, "Ravi", "IT", 40000),
                new Employee2(4, "Sita", "HR", 25000),
                new Employee2(5, "Geeta", "Finance", 35000),
                new Employee2(6, "Ramesh", "Finance", 30000),
                new Employee2(7, "Suresh", "IT", 45000),
                new Employee2(8, "Mohan", "HR", 22000)

        );
        int totalSalary =
                list6.stream().collect(Collectors.summingInt(e -> e.salary));
        System.out.println(totalSalary);

        // Output : 217000

        // Sum of salary per department
        Map<String, Integer> salaryByDept =
                list6.stream().collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.summingInt(e -> e.salary)
                ));
        System.out.println(salaryByDept);


        // Example 10 : Average salary of all employees - Collectors.averagingInt()
        double averageSalary =
                list6.stream().collect(Collectors.averagingInt(e -> e.salary));
        System.out.println(averageSalary);

        // Average salary per department
        Map<String, Double> averageSalaryByDept =
                list6.stream().collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.averagingInt(e -> e.salary)
                ));
        System.out.println(averageSalaryByDept);

        // Example 11 : Max salary per department
        Map<String, Optional<Employee2>> maxSalaryByDept =
                list6.stream().collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.maxBy(Comparator.comparingInt(e -> e.salary))
                ));
        System.out.println(maxSalaryByDept);

         // Max salary among all employees
        Optional<Employee2> maxEmp =
                list6.stream().collect(Collectors.maxBy(
                        Comparator.comparingInt(e -> e.salary)
                ));
        System.out.println(maxEmp);

        // another way using max method
        Optional<Employee2> maxEmp2 = list6.stream()
                .max(Comparator.comparingInt(Employee2::getSalary));
        System.out.println(maxEmp2);

        // Example 12 : Min salary per department
        Map<String, Optional<Employee2>> minSalaryByDept =
                list6.stream().collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.minBy(Comparator.comparingInt(e -> e.salary))
                ));
        System.out.println(minSalaryByDept);

            // Min salary among all employees
        Optional<Employee2> minEmp =
                list6.stream().collect(Collectors.minBy(
                        Comparator.comparingInt(e -> e.salary)
                ));
        System.out.println(minEmp);

        // another way using min method
        Optional<Employee2> minEmp2 = list6.stream()
                .min(Comparator.comparingInt(e -> e.salary));

        System.out.println(minEmp);

        //  Example 13 : Collectors.mapping(Function, Collector)
        // Get employee names by department
        Map<String, List<String>> namesByDept =
                list6.stream().collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.mapping(e -> e.name, Collectors.toList())
                ));
        System.out.println(namesByDept);

        // Get unique employee names by department
        Map<String, Set<String>> uniqueNamesByDept =
                list6.stream().collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.mapping(e -> e.name, Collectors.toSet())
                ));
        System.out.println(uniqueNamesByDept);


        //Collectors.joining()
        //Collectors.joining(delimiter)
        //Collectors.joining(delimiter, prefix, suffix)

        // Collectors.joining()
        String allNames = list6.stream()
                .map(e -> e.name)
                .collect(Collectors.joining(", "));
        System.out.println(allNames);
        // output: Vinoth, Kumar, Ravi

        // Example 14 : Joining employee names by department
        Map<String, String> joinedNamesByDept =
                list6.stream().collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.mapping(e -> e.name, Collectors.joining(", "))
                ));
        System.out.println(joinedNamesByDept);
        // output: {HR=Kumar, IT=Vinoth, Ravi}

        // Example 15 : Collectors.joining() with prefix and suffix
        Map<String, String> joinedNamesWithPrefixSuffix =
                list6.stream().collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.mapping(e -> e.name, Collectors.joining(", ", "[", "]"))
                ));
        System.out.println(joinedNamesWithPrefixSuffix);
         // output: {HR=[Kumar], IT=[Vinoth, Ravi]}


        //Collectors.averagingInt()  with groupingBy
         // Example  : Average salary per department
        List<Employee2> listAvg = Arrays.asList(
                new Employee2(1, "Vinoth", "IT", 50000),
                new Employee2(2, "Kumar", "HR", 30000),
                new Employee2(3, "Ravi", "IT", 70000),
                new Employee2(4, "Arun", "HR", 40000),
                new Employee2(5, "John", "Sales", 60000)
        );
        // groupingBy + averagingInt
        Map<String, Double> resultAvg = listAvg.stream()
                .collect(Collectors.groupingBy(
                        Employee2::getDept,
                        Collectors.averagingInt(Employee2::getSalary)
                ));
        // print output
        resultAvg.forEach((dept, avgSalary) ->
                System.out.println(dept + " -> " + avgSalary));

        // //Collectors.averagingInt()  without  groupingBy
        double avgSalary = listAvg.stream()
                .collect(Collectors.averagingInt(Employee2::getSalary));
        System.out.println("Average Salary of all employees: " + avgSalary);

        // Collectors.maxBy() with groupingBy

        //max() → terminal operation (ends stream)
        //maxBy() → collector (works inside grouping)
        // max()     → single result
        //maxBy()   → group-wise result

        // Highest Salary Employee in Each Department using Collectors.maxBy()
        System.out.println("Highest Salary Employee in Each Department using Collectors.maxBy()");
        List<Employee2> listMaxBy = Arrays.asList(
                new Employee2(1, "Vinoth", "IT", 50000),
                new Employee2(2, "Kumar", "HR", 30000),
                new Employee2(3, "Ravi", "IT", 70000),
                new Employee2(4, "Arun", "HR", 40000),
                new Employee2(5, "John", "Sales", 60000)
        );

        Map<String, Optional<Employee2>> resultMaxBy = listMaxBy.stream()
                .collect(Collectors.groupingBy(
                        Employee2::getDept,
                        Collectors.maxBy(Comparator.comparing(Employee2::getSalary))
                ));
        // print result
        resultMaxBy.forEach((dept, empOpt) -> {
            empOpt.ifPresent(emp ->
                    System.out.println(dept + " -> " + emp.name + " : " + emp.salary));
        });

        //using Collectors.minBy(Comparator)
        System.out.println("Using Collectors.minBy(Comparator)");
        List<Employee2> listMinBy = Arrays.asList(
                new Employee2(1, "Vinoth", "IT", 50000),
                new Employee2(2, "Kumar", "HR", 30000),
                new Employee2(3, "Ravi", "IT", 70000),
                new Employee2(4, "Arun", "HR", 40000),
                new Employee2(5, "John", "Sales", 60000)
        );

        Map<String, Optional<Employee2>> resultMinBy =
                listMinBy.stream().collect(Collectors.groupingBy(
                        Employee2::getDept,
                        Collectors.minBy(Comparator.comparing(Employee2::getSalary))
                ));
        // print result
        resultMinBy.forEach((dept, empOpt) ->
                empOpt.ifPresent(e ->
                        System.out.println(dept + " -> " + e.name + " : " + e.salary)));


        // Collectors.mapping()
        // Collectors.mapping(Function mapper, Collector downstream)
        List<Employee2> listMapping = Arrays.asList(
                new Employee2(1, "Vinoth", "IT", 50000),
                new Employee2(2, "Kumar", "HR", 30000),
                new Employee2(3, "Ravi", "IT", 70000),
                new Employee2(4, "Arun", "HR", 40000),
                new Employee2(5, "John", "Sales", 60000)
        );

        Map<String, List<String>> resultMapping =
                listMapping.stream().collect(Collectors.groupingBy(
                        Employee2::getDept,
                        Collectors.mapping(Employee2::getName, Collectors.toList())
                ));

        resultMapping.forEach((k, v) -> System.out.println(k + " -> " + v));

        System.out.println();
        // Example 15 : Get unique employee names by department using Collectors.mapping() + Collectors.toSet()
        System.out.println("Get unique employee names by department using Collectors.mapping() + Collectors.toSet()");
        Map<String, Set<String>> resultMappingSet =
                listMapping.stream().collect(Collectors.groupingBy(
                        Employee2::getDept,
                        Collectors.mapping(Employee2::getName, Collectors.toSet())
                ));
        resultMappingSet.forEach((k, v) -> System.out.println(k + " -> " + v));

        System.out.println();
        // Example 16 : Get employee salaries by department using Collectors.mapping() + Collectors.toList()
        System.out.println("Get employee salaries by department using Collectors.mapping() + Collectors.toList()");
        Map<String, List<Integer>> resultMappingList =
                listMapping.stream().collect(Collectors.groupingBy(
                        Employee2::getDept,
                        Collectors.mapping(Employee2::getSalary, Collectors.toList())
                ));
        resultMappingList.forEach((k, v) -> System.out.println(k + " -> " + v));


        // Collectors.collectingAndThen(Collector, Function)
        // Example 16 : Get the count of employees in each department as a String
        Map<String, String> countByDeptAsString =
                list6.stream().collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.collectingAndThen(
                                Collectors.counting(),
                                count -> "Count: " + count
                        )
                ));
        System.out.println(countByDeptAsString);
         // output: {HR=Count: 1, IT=Count: 2}


         // Example 17 : Get the maximum salary in each department as a String
        Map<String, String> maxSalaryByDeptAsString =
                list6.stream().collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingInt(e -> e.salary)),
                                maxEmpOpt -> maxEmpOpt.map(e -> "Max Salary: " + e.salary).orElse("No Employees")
                        )
                        ));
        System.out.println(maxSalaryByDeptAsString);
         // output: {HR=Max Salary: 20000, IT=Max Salary:

        // Collectors.reducing()
        // Example 18 : Get the total salary of all employees using reducing
        int totalSalaryUsingReducing =
                list6.stream().collect(Collectors.reducing(
                        0,
                        e -> e.salary,
                        Integer::sum
                ));
        System.out.println(totalSalaryUsingReducing);
            // output: 90000

            // Example 19 : Get the employee with the maximum salary using reducing
        Optional<Employee2> maxSalaryEmpUsingReducing =
                list6.stream().collect(Collectors.reducing(
                        (e1, e2) -> e1.salary > e2.salary ? e1 : e2
                ));
        System.out.println(maxSalaryEmpUsingReducing);
        // output: Optional[Employee2{id=3, name='Ravi', dept='IT', salary=40000}]






        //
    }
}


class Employee {
    int id;
    String name;
    String department;

    Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String toString() {
        return name;
    }
}

class Employee2 {
    int id;
    String name;
    String dept;
    int salary;

    Employee2(int id, String name, String dept, int salary) {
        this.id = id;
        this.name = name;
        this.dept = dept;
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

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public String toString() {
        return "Employee2{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", dept='" + dept + '\'' +
                ", salary=" + salary +
                '}';
    }
}


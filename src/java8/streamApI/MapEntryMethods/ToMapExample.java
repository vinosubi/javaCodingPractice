package java8.streamApI.MapEntryMethods;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ToMapExample {
    public static void main(String[] args) {



        // 1. Basic version (Key + Value)
        // Collectors.toMap(keyMapper,valueMapper)

        // 2. With Merge Function
        // Collectors.toMap(keyMapper, valueMapper, mergeFunction)
        // keyMapper → Key generator.
        // valueMapper → Value generator.
        // mergeFunction → Called when duplicate keys occur.

        // The purpose of the Merge Function is to resolve conflicts when two or more elements produce the
        // same key while collecting into a Map.

        //  Map<String, Employee> map = employees.stream()
        //        .collect(Collectors.toMap(
        //                Employee::getDepartment,
        //                Function.identity(),
        //                (oldValue, newValue) -> oldValue
        //        ));

        //   (oldVal, newVal) -> oldVal     //  Keep the first value
        // (oldVal, newVal) -> newVal     //  Keep the latest value


        // 3. With Merge Function + Map Supplier
        // Collectors.toMap(keyMapper, valueMapper, mergeFunction, mapSupplier)

        //  sample code
        // Map<Integer, Employee> sortedMap = mapRes.entrySet()
        //        .stream()
        //        .sorted(Map.Entry.comparingByKey())
        //        .collect(Collectors.toMap(
        //                Map.Entry::getKey,
        //                Map.Entry::getValue,
        //                (e1, e2) -> e1,
        //                LinkedHashMap::new
        //        ));

        // LinkedHashMap::new        //Creates a LinkedHashMap instead of the default HashMap



        List<Employee3> employees = Arrays.asList(
                new Employee3(1, "Vinoth", "IT"),
                new Employee3(2, "Kumar", "HR"),
                new Employee3(3, "Anu", "IT"),
                new Employee3(4, "Priya", "Finance")
        );

        Map<String, Employee3> map = employees.stream()
                .collect(Collectors.toMap(
                        Employee3::getDepartment,
                        Function.identity(),
                        (oldVal, newVal) -> oldVal
                ));
// here key is Department.  so mergefunction check key
        map.forEach((k, v) -> System.out.println(k + " -> " + v));

    }
}


class Employee3 {
    private int id;
    private String name;
    private String department;

    public Employee3(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Employee{id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}

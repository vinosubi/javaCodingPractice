package java8.streamApI.groupByMethod;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TestGroupby {
    public static void main(String[] args) {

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

         List<String> collect = list6.stream().collect(Collectors.mapping(e -> e.getName(), Collectors.toList()));
         collect.forEach(e-> {
             System.out.println(e);
         });

        //  Joining employee names by department
        Map<String, List<Employee2>> res1 = list6.stream().collect(Collectors.groupingBy(e ->e.getDept()));
        res1.forEach((k,v )-> {
            System.out.println( k + "  " + v);
        });

        Map<String, List<String>> res2 = list6.stream().collect(Collectors.groupingBy(e ->e.getDept(),
                Collectors.mapping(e-> e.getName(), Collectors.toList())));
        res2.forEach((k,v )-> {
            System.out.println( k + "  " + v);
        });

        Map<String, String> res3 = list6.stream().collect(Collectors.groupingBy(
                e -> e.dept,
                Collectors.mapping(e -> e.name, Collectors.joining(", "))
        ));
        res3.forEach((k,v )-> {
            System.out.println( k + "  " + v);
        });




    }
}

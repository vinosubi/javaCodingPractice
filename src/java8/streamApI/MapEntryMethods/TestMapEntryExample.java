package java8.streamApI.MapEntryMethods;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class TestMapEntryExample {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Vinoth", 25, 30000, "Male", "IT", "Chennai", 2020),
                new Employee(2, "Kumar", 28, 40000, "Male", "HR", "Salem", 2019),
                new Employee(3, "Anu", 26, 35000, "Female", "IT", "Chennai", 2021)
        );


        Map<Integer, Employee> mapRes = employees.stream().collect(
                Collectors.toMap(e->e.getId(), e->e));
        mapRes.forEach((k,v) -> {
            System.out.println(k + " = " + v);
        });

        Set<Integer> keydata = mapRes.keySet();
        for(Integer e : keydata)
        {
            System.out.println(e);
        }





    }
}




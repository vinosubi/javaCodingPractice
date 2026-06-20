package java8.streamApI.FlatMap;

import java8.streamApI.EmployeeBasic2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapExample1 {

    public static void main(String[] args) {

        List<EmployeeBasic2> employees = Arrays.asList(
                new EmployeeBasic2("Vinoth", Arrays.asList("1111", "2222")),
                new EmployeeBasic2("Kumar", Arrays.asList("3333", "4444"))
        );

        List<String> phones = employees.stream()
                .flatMap(emp -> emp.getPhones().stream())
                .collect(Collectors.toList());

        System.out.println(phones);
    }
}

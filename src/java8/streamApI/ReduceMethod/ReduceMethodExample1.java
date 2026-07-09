package java8.streamApI.ReduceMethod;

import java.util.Arrays;
import java.util.List;

// reduce() takes many values and combines them into one final value.
public class ReduceMethodExample1 {
    public static void main(String[] args) {

        // Suppose numbers are:
        // 1 2 3 4 5
        //If you add all numbers:
        // 1 + 2 + 3 + 4 + 5 = 15


        // Synatx
        // reduce(initialValue, (a, b) -> operation)

        List<Integer> numbers = Arrays.asList(1,2,3,4,5);
        int sum = numbers.stream()
                .reduce(0, (a, b) -> a + b);
        System.out.println(sum);


        List<Integer> list = List.of(10, 20, 30, 40);
        int sum1 = list.stream()
                .reduce(0, Integer::sum);
        System.out.println(sum1);


        List<Integer> list2 = List.of(2,3,4);
        int product2 = list2.stream()
                .reduce(1, (a,b)->a*b);
        System.out.println(product2);


        List<EmployeeReduce> employees = List.of(
                new EmployeeReduce("A",50000),
                new EmployeeReduce("B",60000),
                new EmployeeReduce("C",70000)
        );

        int total = employees.stream()
                .map(EmployeeReduce::getSalary)
                .reduce(0,Integer::sum);
        System.out.println(total);

    }
}

class EmployeeReduce {
    String name;
    int salary;

    EmployeeReduce(String name,int salary){
        this.name=name;
        this.salary=salary;
    }

    int getSalary(){
        return salary;
    }
}

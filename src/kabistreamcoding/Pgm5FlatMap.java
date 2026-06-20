package kabistreamcoding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Pgm5FlatMap {
    public static void main(String[] args) {

        List<Employee2> list = Arrays.asList(
                new Employee2(1, "Alice", Arrays.asList("Java", "Spring")),
                new Employee2(2, "Bob", Arrays.asList("Python", "Django")),
                new Employee2(3, "Charlie", Arrays.asList("Java", "React"))
        );

        System.out.println("All Skills:");

        list.stream()
                .map(emp -> emp.getSkills())   // returns List<String>
                .forEach(System.out::println);

        System.out.println();

        System.out.println("using Flap Map");
        list.stream()
                .flatMap(emp -> emp.getSkills().stream())
                .forEach(System.out::println);

    }
}


class Employee2 {
    int id;
    String name;
    List<String> skills;

    Employee2(int id, String name, List<String> skills) {
        this.id = id;
        this.name = name;
        this.skills = skills;
    }

    public List<String> getSkills() {
        return skills;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + skills;
    }
}
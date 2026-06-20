package java8.streamApI;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class InterviewStreamAPICoding {

        public static void main(String[] args) {

            // Example 1 : Print Repeated/duplicate character from string
            System.out.println("Example 1 : Print Repeated/duplicate character from string");

            String inputData = "Hello, World!";
            System.out.println("Input String : " + inputData);

            String duplicateCharacters = inputData.chars()
                    .mapToObj(ch -> (char) ch)
                     .filter(Character::isLetter)
                    .collect(Collectors.groupingBy(ch -> ch, Collectors.counting()))
                    .entrySet()
                    .stream()
                    .filter(entry -> entry.getValue() > 1)
                    .map(Map.Entry::getKey)
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            System.out.println("Duplicate characters: " + duplicateCharacters);

            // Output : Duplicate characters: l, o


            Map<Character, Long> data = inputData.chars()
                    .mapToObj(ch -> (char) ch)
                    .filter(Character::isLetter)
                    .collect(Collectors.groupingBy(ch -> ch, Collectors.counting()))
                    .entrySet()
                    .stream()
                    .filter(entry -> entry.getValue() > 1)
                    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
            System.out.println("Duplicate characters: " + data);

                // Output : Duplicate characters: {o=2, l=3}


            System.out.println();
            System.out.println("------------------------------");


            //  Example 2 : Print First Repeated/duplicate character from string
            System.out.println("Example 2 : Print First Repeated/duplicate character from string");

            String inputData2 = "Hello, World!";
            System.out.println("Input String : " + inputData2);

            Character result = inputData2.chars()
                    .mapToObj(ch -> (char) ch)
                    .filter(Character::isLetter)
                    .map(Character::toLowerCase)
                    .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                    .entrySet()
                    .stream()
                    .filter(entry -> entry.getValue() > 1L)
                    .map(entry -> entry.getKey())
                    .findFirst()
                    .get();

            System.out.println("First duplicate character: " + result);
            // Output : First duplicate character: l


            System.out.println();
            System.out.println("------------------------------");

            // Find the first non-repeated character in a given string
            String input = "stress";
            Character result1 = input.chars() // IntStream
                    .mapToObj(c -> (char) c) // convert to Character
                    .collect(Collectors.groupingBy(
                            Function.identity(),
                            LinkedHashMap::new, // maintains order
                            Collectors.counting()
                    ))
                    .entrySet()
                    .stream()
                    .filter(entry -> entry.getValue() == 1)
                    .map(Map.Entry::getKey)
                    .findFirst()
                    .orElse(null);
            System.out.println(result1); // Output: t

            System.out.println();
            System.out.println("------------------------------");

            //  Find duplicate elements in an array or list.
            List<Integer> list = Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6);

            Set<Integer> duplicates = list.stream()
                    .collect(Collectors.groupingBy(
                            Function.identity(),
                            Collectors.counting()
                    ))
                    .entrySet()
                    .stream()
                    .filter(entry -> entry.getValue() > 1)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toSet());

            System.out.println(duplicates);
            // Output: [1, 2]


            System.out.println();
            System.out.println("------------------------------");


            // Sort a list of custom objects (e.g., Employee) based on multiple fields.
            List<EmployeeObj> employees = EmployeeData.getEmployeeObjs();
            // Sort by: department (ASC) → salary (DESC) → hireDate (ASC)
            List<EmployeeObj> sorted = employees.stream()
                    .sorted(
                            Comparator.comparing(EmployeeObj::getDepartment)
                                    .thenComparing((e) -> -e.getSalary())  // descending salary
                                    .thenComparing(EmployeeObj::getHireDate)
                    )
                    .collect(Collectors.toList());

            sorted.forEach(System.out::println);

            // Example 4 : Join a list of strings into a single string with a delimiter.
            System.out.println();
            System.out.println("------------------------------");
            List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
            String result3 = names.stream()
                    .collect(Collectors.joining(", "));
            System.out.println(result3);
            // Output: Alice, Bob, Charlie

      // Without Space (just commas)
            System.out.println();
            System.out.println("------------------------------");
            String result4 = names.stream()
                    .collect(Collectors.joining(","));
            System.out.println(result4);
            // Output: Alice,Bob,Charlie

            // With Prefix and Suffix
            System.out.println();
            System.out.println("------------------------------");
            String result5 = names.stream()
                    .collect(Collectors.joining(", ", "[", "]"));
            System.out.println(result5);
            // Output: [Alice, Bob, Charlie]

            // Join first names of employees
            System.out.println();
            System.out.println("------------------------------");
              List<EmployeeObj> employees2 = EmployeeData.getEmployeeObjs();
            String result2 = employees2.stream()
                    .map(EmployeeObj::getFirstName)
                    .collect(Collectors.joining(", "));
            System.out.println(result);


            // Example 5 : Flatten a list of lists (e.g., List<List<String>>) into a single list.
            System.out.println();
            System.out.println("------------------------------");

            List<EmployeeObj2> employees1 = Arrays.asList(
                    new EmployeeObj2("Alice", Arrays.asList("Java", "Spring", "SQL")),
                    new EmployeeObj2("Bob", Arrays.asList("JavaScript", "React")),
                    new EmployeeObj2("Charlie", Arrays.asList("Python", "Django", "ML"))
            );

            List<String> allSkills = employees1.stream()
                    .map(EmployeeObj2::getSkills)       // Stream<List<String>>
                    .flatMap(List::stream)          // Stream<String>
                    .collect(Collectors.toList());
            System.out.println(allSkills);
                // Output: [Java, Spring, SQL, JavaScript, React, Python, Django, ML]

            // Reverse a list of integers using Stream API
            System.out.println();
            System.out.println("------------------------------");
//            List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
//            List<Integer> reversed = IntStream.range(0, list.size())
//                    .mapToObj(i -> list1.get(list1.size() - 1 - i))
//                    .collect(Collectors.toList());
//            System.out.println(reversed);

                // Output: [5, 4, 3, 2, 1]


            // Count the occurrence of each word in a sentence
            System.out.println();
            System.out.println("------------------------------");
            String sentence = "java is great java is powerful java";

            Map<String, Long> wordCount = Arrays.stream(sentence.split(" "))
                    .collect(Collectors.groupingBy(
                            word -> word,
                            Collectors.counting()
                    ));

            System.out.println(wordCount);
            // {java=3, is=2, great=1, powerful=1}


            // second hight repeated character in a string
            System.out.println();
            System.out.println("------------------------------");
            String input3 = "hello world";

                Map<Character, Long> charCount = input3.chars()
                        .mapToObj(ch -> (char) ch)
                        .filter(Character::isLetter)
                        .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

                List<Map.Entry<Character, Long>> sortedChars = charCount.entrySet()
                        .stream()
                        .sorted(Map.Entry.<Character, Long>comparingByValue().reversed())
                        .collect(Collectors.toList());

                if (sortedChars.size() > 1) {
                    Map.Entry<Character, Long> secondMostFrequent = sortedChars.get(1);
                    System.out.println("Second most frequent character: " + secondMostFrequent.getKey() + " with count: " + secondMostFrequent.getValue());
                } else {
                    System.out.println("Not enough characters to determine the second most frequent.");
                }

                // Find the second highest (or second largest) number in a list.
                System.out.println();
                System.out.println("------------------------------");
                List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);
                Optional<Integer> secondHighest = numbers.stream()
                        .sorted(Comparator.reverseOrder())
                        .skip(1)
                        .findFirst();
                secondHighest.ifPresent(num -> System.out.println("Second highest number: " + num));
                // Output: Second highest number: 40

            // Partition a list of numbers into odd and even using partitioningBy.
            System.out.println();
            System.out.println("------------------------------");
            List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
            Map<Boolean, List<Integer>> partitioned = nums.stream()
                    .collect(Collectors.partitioningBy(n -> n % 2 == 0));
            System.out.println("Even numbers: " + partitioned.get(true));
            System.out.println("Odd numbers: " + partitioned.get(false));
                // Output: Even numbers: [2, 4, 6, 8, 10]
                // Output: Odd numbers: [1, 3, 5, 7, 9]


            // Reverse each word in a sentence using Streams.
            System.out.println();
            System.out.println("------------------------------");
            String sentence2 = "Hello World";
            String reversedWords = Arrays.stream(sentence2.split(" "))
                    .map(word -> new StringBuilder(word).reverse().toString())
                    .collect(Collectors.joining(" "));
            System.out.println(reversedWords);
                // Output: olleH dlroW


            // Perform multiple aggregate operations in one pass (sum, count, average, min, max) using summarizingDouble using employee salary data.

            System.out.println();
            System.out.println("------------------------------");
            List<EmployeeObj> employeeObjs = EmployeeData.getEmployeeObjs();
            DoubleSummaryStatistics stats = employeeObjs.stream()
                    .collect(Collectors.summarizingDouble(EmployeeObj::getSalary));

            System.out.println("Total Salary: " + stats.getSum());
            System.out.println("Average Salary: " + stats.getAverage());
            System.out.println("Minimum Salary: " + stats.getMin());
            System.out.println("Maximum Salary: " + stats.getMax());


            // Output:
            // Total Salary: 257000.0
            // Average Salary: 64250.0
            // Minimum Salary: 52000.0
             // Maximum Salary: 85000.0


            // Find the first non-repeated character in a string using Streams.
            System.out.println();
            System.out.println("------------------------------");
            String input4 = "swiss";
            Character firstNonRepeated = input4.chars()
                    .mapToObj(c -> (char) c)
                    .collect(Collectors.groupingBy(
                            Function.identity(),
                            LinkedHashMap::new,
                            Collectors.counting()
                    ))
                    .entrySet()
                    .stream()
                    .filter(entry -> entry.getValue() == 1)
                    .map(Map.Entry::getKey)
                    .findFirst()
                    .orElse(null);
            System.out.println("First non-repeated character: " + firstNonRepeated);
                // Output: First non-repeated character: w


            // Find the top N elements (e.g., top 3 highest salaries) using limit after sorting.
            System.out.println();
            System.out.println("------------------------------");
            int N = 3;
            List<EmployeeObj> topSalaries = employeeObjs.stream()
                    .sorted(Comparator.comparingDouble(EmployeeObj::getSalary).reversed())
                    .limit(N)
                    .collect(Collectors.toList());
            System.out.println("Top " + N + " highest salaries:");
            topSalaries.forEach(emp -> System.out.println(emp.getFirstName() + "  - " + emp.getSalary()));
                    // Output:
                    // Top 3 highest salaries:
                    // Rajesh - 85000.0
                    // Priya - 65000.0
                    // Anand - 52000.0


            // Find duplicate elements in a list using Streams (grouping + filtering count > 1).
            System.out.println();
            System.out.println("------------------------------");
            List<String> items = Arrays.asList("apple", "banana", "orange", "apple", "grape", "banana");
            Set<String> duplicates1 = items.stream()
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                    .entrySet()
                    .stream()
                    .filter(entry -> entry.getValue() > 1)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toSet());
            System.out.println("Duplicate items: " + duplicates1);
            // Output: Duplicate items: [apple, banana]




        }
}


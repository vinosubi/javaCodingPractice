package java8.StringMethods;

public class SplitExample1 {

    public static void main(String[] args) {

        // syntax
        //  String[] result = str.split("delimiter");
        //  String[] result = str.split("delimiter", limit);

        // delimiter → regex pattern used to split the string
        // limit → controls number of splits


        String text = "apple,banana,mango";
        String[] fruits = text.split(",");
        for(String fruit : fruits) {
            System.out.println(fruit);
        }

        String sentence = "Java is powerful";
        String[] words = sentence.split(" ");
        for(String w : words) {
            System.out.println(w);
        }


        // Split by Multiple Spaces
        String text1 = "Java   Python   C++";
        String[] langs = text1.split("\\s+");
        for(String lang : langs) {
            System.out.println(lang);
        }

        // \\s+ means:
        // \\s → whitespace
        //+ → one or more spaces


        String file = "notes.txt";
        String[] arr = file.split("\\.");
        for(String s : arr) {
            System.out.println(s);
        }

        // file.split(".");
        // it will split at every character, not just at a dot (.)
        // That’s why we use:
        //  "\\."

        // Explanation:
        //
        //\. → in regex, this means “literal dot”
        //But in Java strings, \ itself is an escape character
        //So to represent \. inside a Java string, you must write:


        // Split with Limit
        String text2 = "a,b,c,d";
        String[] arr2 = text2.split(",", 2);
        for(String s : arr2) {
            System.out.println(s);
        }

        // Split Each Character
        String word = "JAVA";
        String[] letters = word.split("");
        for(String ch : letters) {
            System.out.println(ch);
        }


        // Split by Pipe Symbol (|)
        String text3 = "red|green|blue";
        String[] colors = text3.split("\\|");
        for(String c : colors) {
            System.out.println(c);
        }

    }
}

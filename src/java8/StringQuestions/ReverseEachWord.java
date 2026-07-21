package java8.StringQuestions;

public class ReverseEachWord {
    public static void main(String[] args) {

        String str = "Hello World Java";

        String[] words = str.split(" ");

        for (String word : words) {

            String rev = "";
            for (int i = word.length() - 1; i >= 0; i--) {
                rev += word.charAt(i);
            }
            System.out.print(rev);

            System.out.print(" ");
        }

    }
}

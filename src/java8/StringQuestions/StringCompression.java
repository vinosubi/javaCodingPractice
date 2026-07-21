package java8.StringQuestions;

public class StringCompression {
    public static void main(String[] args) {

        String str = "aaabbccccd";
        StringBuilder sb = new StringBuilder();

        int count = 1;

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == str.charAt(i - 1)) {
                count++;
            } else {
                sb.append(str.charAt(i - 1));
                if (count > 1) {
                    sb.append(count);
                }
                count = 1;
            }
        }

        // Handle the last character
        sb.append(str.charAt(str.length() - 1));
        if (count > 1) {
            sb.append(count);
        }

        System.out.println(sb);
    }
}

package java8.StringQuestions;

public class StringRotation {
    // Check if s2 is a rotation of s1
    public static boolean isRotation(String s1, String s2) {
        if (s1 == null || s2 == null) {
            return false;
        }

        if (s1.length() != s2.length()) {
            return false;
        }

        return (s1 + s1).contains(s2);
    }

    // Left rotate by one position
    public static String leftRotate(String str) {
        if (str == null || str.length() <= 1) {
            return str;
        }

        return str.substring(1) + str.charAt(0);
    }

    // Right rotate by one position
    public static String rightRotate(String str) {
        if (str == null || str.length() <= 1) {
            return str;
        }

        return str.charAt(str.length() - 1)
                + str.substring(0, str.length() - 1);
    }

    public static void main(String[] args) {

        String str = "ABCDE";

        System.out.println("Original String      : " + str);
        System.out.println("Left Rotation        : " + leftRotate(str));
        System.out.println("Right Rotation       : " + rightRotate(str));

        String s1 = "ABCD";
        String s2 = "CDAB";

        if (isRotation(s1, s2)) {
            System.out.println("\"" + s2 + "\" is a rotation of \"" + s1 + "\"");
        } else {
            System.out.println("\"" + s2 + "\" is NOT a rotation of \"" + s1 + "\"");
        }
    }
}

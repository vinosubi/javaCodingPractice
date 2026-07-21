package java8.streamApI;

import java.util.*;
import java.util.stream.Collectors;

public class TestPractice {

    public static void main(String[] args) {


        String a = "Hello1";
        String b = "World";


         a = a + b;

       // System.out.println(c);

         // H e l  l  o 1  W o r   l  d
         // 0 1 2 3 4  5  6 7  8 9  10

        b = a.substring(0, a.length()-b.length() );
        a = a.substring(b.length());
        System.out.println("Value of A " + a);
        System.out.println("Value of B " + b);













        //  Group the Employees by city



    }
}

package java8.Array.Basic;

public class Pgm1Array {
    public static void main(String[] args) {

        // 1. Declare + allocate
        int[] arr1 = new int[5]; // default values : 0, 0, 0, 0, 0

        // 2. Declare + allocate + initialize
        int[] arr2 = new int[] {10, 20, 30, 40, 50};

        // 3. Declare + allocate + initialize (short hand)
        int[] arr3 = {100, 200, 300, 400, 500};

        // 4. Multidimensional array  // 3 rows, 4 columns
        int[][] matrix = new int[3][4];

        //or


        int[][] matrix1 = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };

    }
}

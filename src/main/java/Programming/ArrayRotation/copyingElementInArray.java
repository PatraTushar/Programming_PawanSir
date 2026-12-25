package Programming.ArrayRotation;

import java.util.Arrays;

public class copyingElementInArray {

    static int[] copy(int[] arr) {

        int n = arr.length;
        int[] res = new int[n];

        for (int i = 0; i < n; i++) {

            res[n - i - 1] = arr[i];
        }

        return res;
    }

    static int countEven(int[] arr) {

        int n = arr.length;
        int even = 0;

        for (int ele : arr) {

            if (ele % 2 == 0) even++;
        }

        return even;
    }

    static int[] copyEven(int[] arr) {

        int n = arr.length;
        int countEven = countEven(arr);


        if (countEven > 0) {

            int[] res = new int[countEven];

            int index = 0;

            for (int i = 0; i < n; i++) {

                if (arr[i] % 2 == 0) {

                    res[index++] = arr[i];
                }
            }

            return res;
        } else System.out.println(" we cannot create an array ");


        return new int[0];


    }


    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int[] res = copy(arr);
        System.out.println(Arrays.toString(res));


        int[] arr1 = {10, 11, 12, 13, 14, 15, 16, 98};
        int[] res1 = copyEven(arr1);
        System.out.println(Arrays.toString(res1));


    }
}

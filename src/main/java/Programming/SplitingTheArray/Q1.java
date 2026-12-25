package Programming.SplitingTheArray;

import java.util.Arrays;

public class Q1 {

    static void separateOddAndEven(int[] arr) {

        int n = arr.length;
        int odd = 0;
        int even = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 == 0) even++;
            else odd++;
        }

        int[] oddArray = new int[odd];
        int[] evenArray = new int[even];

        int p1 = 0;
        int p2 = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 == 0) evenArray[p1++] = arr[i];
            else oddArray[p2++] = arr[i];
        }


        System.out.println(Arrays.toString(oddArray));
        System.out.println(Arrays.toString(evenArray));
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        separateOddAndEven(arr);
    }
}

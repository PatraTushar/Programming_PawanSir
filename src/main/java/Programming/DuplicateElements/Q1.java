package Programming.DuplicateElements;

import java.util.Arrays;

public class Q1 {

    static int min = Integer.MIN_VALUE;

    static int[] removeDuplicates(int[] arr) {

        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n - 1; i++) {

            if (arr[i] != min) {

                for (int j = i + 1; j < n; j++) {

                    if (arr[j] != min && arr[i] == arr[j]) {

                        arr[j] = min;
                        count++;
                    }


                }

            }


        }


        if (count > 0) {

            int[] res = new int[n - count];
            int p = 0;

            for (int i = 0; i < n; i++) {

                if (arr[i] != min) {

                    res[p++] = arr[i];
                }
            }

            return res;
        }

        return arr;
    }

    public static void main(String[] args) {

        int[] arr = {2, 3, 4, 3, 1, 7, 9, 2};
        int[] result = removeDuplicates(arr);
        System.out.println(Arrays.toString(result));
    }
}

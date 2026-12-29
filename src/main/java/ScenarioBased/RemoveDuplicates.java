package ScenarioBased;

import java.util.Arrays;

public class RemoveDuplicates {

    static int[] duplicateRemoved(int[] arr) {

        int n = arr.length;
        int count = 0;


        for (int i = 0; i < n - 1; i++) {

            for (int j = i + 1; j < n; j++) {

                if (arr[j] == arr[i]) {

                    count++;
                    arr[j] = Integer.MIN_VALUE;
                }
            }


        }

        int[] res = new int[n-count];
        int p = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] != Integer.MIN_VALUE) {

                res[p++] = arr[i];
            }
        }

        return res;

    }

    public static void main(String[] args) {

        int[] input = {5, 3, 5, 8, 3};
        int[] res = duplicateRemoved(input);
        System.out.println(Arrays.toString(res));

    }
}

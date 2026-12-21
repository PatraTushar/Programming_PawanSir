package Programming.ArrayRotation;

import java.util.Arrays;

public class sortInDescending {

    static void swap(int[] arr, int i, int j) {

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void sort(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = i + 1; j < n; j++) {

                if (arr[i] < arr[j]) {

                    swap(arr, i, j);
                }
            }
        }

    }


    public static void main(String[] args) {


        int[] arr = {9, 5, 3, 4, 1, 2};
        sort(arr);
        System.out.println(Arrays.toString(arr));

    }
}

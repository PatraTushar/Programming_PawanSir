package Programming.ArrayRotation;

import java.util.Arrays;

public class bubbleSort {

    static void swap(int[] arr, int i, int j) {

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void sortInAsc(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            boolean swapped = false;

            for (int j = 1; j < n - i; j++) {

                if (arr[j - 1] > arr[j]) {

                    swap(arr, j - 1, j);
                    swapped = true;

                }
            }

            if (!swapped) break;
        }
    }

    static void sortInDesc(int[] arr){

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            boolean swapped = false;

            for (int j = 1; j < n - i; j++) {

                if (arr[j - 1] < arr[j]) {

                    swap(arr, j - 1, j);
                    swapped = true;

                }
            }

            if (!swapped) break;
        }

    }

    public static void main(String[] args) {

        int[] arr = {9, 5, 3, 4, 1, 2};
        sortInAsc(arr);
        System.out.println(Arrays.toString(arr));

        int[] arr1={4,19,45,21,5};
        sortInDesc(arr1);
        System.out.println(Arrays.toString(arr1));

    }
}

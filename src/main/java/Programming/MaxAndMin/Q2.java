package Programming.MaxAndMin;

import java.util.Arrays;

public class Q2 {


    static void mergeSort(int[] arr, int low, int mid, int high) {

        int[] res = new int[high - low + 1];
        int i = low;
        int j = mid + 1;
        int p = 0;

        while (i <= mid && j <= high) {

            if (arr[i] < arr[j]) res[p++] = arr[i++];

            else res[p++] = arr[j++];
        }

        while (i <= mid) {

            res[p++] = arr[i++];
        }

        while (j <= high) {

            res[p++] = arr[j++];
        }

        int length = res.length;

        for (int a = 0; a < length; a++) {

            arr[low++] = res[a];
        }

    }


    static void merge(int[] arr, int low, int high) {


        if (low >= high) return;

        int mid = low + (high - low) / 2;

        merge(arr, low, mid);
        merge(arr, mid + 1, high);
        mergeSort(arr, low, mid, high);

    }


//    static int findNthLargest(int[] arr) {
//
//
//    }

    public static void main(String[] args) {

        int[] arr = {5, 2, 4, 7, 1, 3};
        merge(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}

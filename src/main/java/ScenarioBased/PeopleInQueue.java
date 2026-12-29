package ScenarioBased;

import java.util.Arrays;

public class PeopleInQueue {

    static void swap(int[] arr, int i, int j) {

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void reverse(int[] arr, int left, int right) {

        int n = arr.length;
        while (left < right) {

            swap(arr, left, right);
            left++;
            right--;
        }
    }

    public static void rotation(int[] queue, int k) {

        int n = queue.length;

        k = k % n;

        reverse(queue, 0, k - 1);
        reverse(queue, k, n - 1);
        reverse(queue, 0, n - 1);


    }

    public static void main(String[] args) {

        int[] queue = {101, 102, 103, 104, 105};
        int k=2;
        rotation(queue,k);

        System.out.println(Arrays.toString(queue));

    }
}

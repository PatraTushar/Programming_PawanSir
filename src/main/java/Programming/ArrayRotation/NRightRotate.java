package Programming.ArrayRotation;

import java.util.Arrays;

public class NRightRotate {

    static void rotateRightOnce(int[] arr) {

        int n = arr.length;

        int temp = arr[n - 1];
        for (int i = n - 1; i > 0; i--) {

            arr[i] = arr[i - 1];
        }

        arr[0] = temp;
    }


    static void rightRotateNTimes(int[] arr, int n) {

        for (int i = 0; i < n; i++) {

            rotateRightOnce(arr);
        }

    }

    public static void main(String[] args) {

        int[] arr = {5, 7, 9, 4, 0, 1};
        int n = 3;
        rightRotateNTimes(arr, n);
        System.out.println(Arrays.toString(arr));

    }
}

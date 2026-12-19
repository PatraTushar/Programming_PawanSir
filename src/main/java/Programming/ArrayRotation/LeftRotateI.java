package Programming.ArrayRotation;

import java.util.Arrays;

public class LeftRotateI {

    static void leftRotationFromGivenIndex(int[] arr, int index) {

        int n = arr.length;

        if (index >= 0 && index < n) {

            int temp = arr[index];

            for (int i = index; i < n - 1; i++) {

                arr[i] = arr[i + 1];
            }

            arr[n - 1] = temp;
        } else System.out.println(" Index Out Of Range ");
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int index=2;
        System.out.println(Arrays.toString(arr));
        leftRotationFromGivenIndex(arr, index);
        System.out.println(Arrays.toString(arr));
    }
}

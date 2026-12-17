package Programming.ArrayRotation;

import java.util.Arrays;

public class rightRotation {

    static void rotateRightOnce(int[] arr) {

        int n = arr.length;

        int temp = arr[n - 1];
        for (int i = n - 1; i > 0; i--) {

            arr[i] = arr[i - 1];
        }

        arr[0] = temp;
    }

    public static void main(String[] args) {

        int[] arr = {5,7,9,4,0,1};
        rotateRightOnce(arr);
        System.out.println(Arrays.toString(arr));

    }
}

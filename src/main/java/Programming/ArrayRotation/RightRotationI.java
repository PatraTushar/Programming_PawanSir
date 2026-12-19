package Programming.ArrayRotation;

import java.util.Arrays;

public class RightRotationI {

    static void rightRotationFromGivenIndex(int[] arr, int index) {

        int n = arr.length;


        if (index >= 0 && index < n) {

            int temp = arr[index];

            for (int i = index; i > 0; i--) {

                arr[i] = arr[i - 1];
            }

            arr[0] = temp;


        } else System.out.println(" Index Out Of Range ");


    }

    public static void main(String[] args) {

        int[] arr = {2, 3, 7, 6, 4};
        int index = 3;
        System.out.println(Arrays.toString(arr));
        rightRotationFromGivenIndex(arr, index);
        System.out.println(Arrays.toString(arr));
    }
}

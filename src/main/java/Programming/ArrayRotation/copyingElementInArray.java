package Programming.ArrayRotation;

import java.util.Arrays;

public class copyingElementInArray {

    static int[] copy(int[] arr) {

        int n = arr.length;
        int[] res = new int[n];

        for (int i = 0; i < n; i++) {

            res[n - i - 1] = arr[i];
        }

        return res;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int[] res = copy(arr);
        System.out.println(Arrays.toString(res));
    }
}

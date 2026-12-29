package ScenarioBased;

import java.util.Arrays;

public class Combination {

    static int[] combine(int[] a, int[] b) {

        int m = a.length;
        int n = b.length;

        int[] res = new int[m + n];
        int length = res.length;

        for (int i = 0; i < length; i++) {

            if (i < m) {

                res[i] = a[i];
            } else {

                res[i] = b[i-m];
            }
        }

        return res;
    }

    public static void main(String[] args) {

        int[] a = {1, 2, 3};
        int[] b = {4, 5};

        int[] result=combine(a,b);
        System.out.println(Arrays.toString(result));
    }
}

package Programming.ArrayRotation;

import java.util.Arrays;

public class mergingArrayElements {

    static int[] merge(int[] arr1, int[] arr2) {

        int m = arr1.length;
        int n = arr2.length;

        int[] res = new int[m + n];
        int p = 0;

        for (int i = 0; i < m; i++) {

            res[p++] = arr1[i];

        }

        for (int i = 0; i < n; i++) {

            res[p++] = arr2[i];
        }


        return res;
    }


    static int[] mergeI(int[] a, int[] b) {

        int m = a.length;
        int n = b.length;
        int[] res = new int[m + n];

        int length = res.length;


        for (int index = 0; index < length; index++) {

            if (index < m) {

                res[index] = a[index];
            } else {

                res[index] = b[index - m];
            }
        }

        return res;


    }


    static int[] mergeII(int[] a, int[] b, int[] c) {

        int m = a.length;
        int n = b.length;
        int o = c.length;

        int[] res = new int[m + n + o];
        int length = res.length;

        for (int i = 0; i < length; i++) {

            if (i < m) {

                res[i] = a[i];
            } else if (i < (m + n)) {

                res[i] = b[i - m];
            } else {

                res[i] = c[i - (m + n)];
            }
        }

        return res;
    }

    public static void main(String[] args) {

        int[] a = {2, 5, 7, 9};
        int[] b = {11, 6, 3};

        int[] result = merge(a, b);
        //System.out.println(Arrays.toString(result));


        int[] a1 = {2, 5, 7};
        int[] b1 = {11, 6, 3, 4};

        int[] result1 = mergeI(a1, b1);
        // System.out.println(Arrays.toString(result1));


        int[] a2 = {12, 53, 72};
        int[] b2 = {11, 6, 3, 41};
        int[] c2 = {19, 39, 4, 29};
        int[] res2=mergeII(a2,b2,c2);
        System.out.println(Arrays.toString(res2));


    }
}

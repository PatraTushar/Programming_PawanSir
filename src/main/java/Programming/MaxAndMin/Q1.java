package Programming.MaxAndMin;

public class Q1 {

    static int findMax(int[] arr) {

        int n = arr.length;
        int max = arr[0];

        for (int i = 1; i < n; i++) {

            if (arr[i] > max) max = arr[i];

        }

        return max;
    }


    static int findMin(int[] arr) {

        int n = arr.length;
        int min = arr[0];

        for (int i = 1; i < n; i++) {

            if (arr[i] < min) min = arr[i];
        }

        return min;
    }

    public static void main(String[] args) {

        int[] arr = {5, 2, 4, 7, 1, 3};
        System.out.println(findMax(arr));
        System.out.println(findMin(arr));
    }
}


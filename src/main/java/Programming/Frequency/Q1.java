package Programming.Frequency;

public class Q1 {

    static int min = Integer.MIN_VALUE;

    static void printFrequency(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            if (arr[i] == min) continue;

            int count = 1;

            for (int j = i + 1; j < n; j++) {

                if (arr[j] == min) continue;

                if (arr[j] == arr[i]) {

                    count++;
                    arr[j] = min;
                }

            }

            System.out.println(" Frequency of " + arr[i] + " = " + count);
        }


    }

    public static void main(String[] args) {

        int[] arr = {2, 1, 3, 2, 1, 5, 3, 4};
        printFrequency(arr);
    }
}

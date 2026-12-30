package Programming.Frequency;

public class Q2 {

    static int min = Integer.MIN_VALUE;


    static void maxFreqElement(int[] arr) {

        int n = arr.length;
        int maxFreq = 0;
        int ele = -1;


        for (int i = 0; i < n; i++) {

            if (arr[i] == min) continue;

            int freq = 1;

            for (int j = i + 1; j < n; j++) {

                if (arr[j] == min) continue;

                if (arr[j] == arr[i]) {

                    freq++;
                    arr[j] = min;

                }

            }


            if (freq > maxFreq) {

                maxFreq = freq;
                ele = arr[i];


            }


        }


        System.out.println(" Frequency Of " + ele + " = " + maxFreq);


    }


    static void minFreqElement(int[] arr) {

        int n = arr.length;
        int minFreq = Integer.MAX_VALUE;
        int ele =-1;


        for (int i = 0; i < n; i++) {

            if (arr[i] == min) continue;

            int freq = 1;

            for (int j = i + 1; j < n; j++) {

                if (arr[j] == min) continue;

                if (arr[j] == arr[i]) {

                    freq++;
                    arr[j] = min;

                }

            }


            if (freq < minFreq) {

                minFreq = freq;
                ele = arr[i];


            }


        }


        System.out.println(" Frequency Of " + ele + " = " + minFreq);


    }

    public static void main(String[] args) {

        int[] arr = {2, 1, 3, 2, 1, 5, 3, 4};
        maxFreqElement(arr);

        int[] arr1={2,1,3,2,1,5,3,4};
        minFreqElement(arr1);
    }
}

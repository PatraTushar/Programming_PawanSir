package Programming.SplitingTheArray;

import java.util.Arrays;

public class Q2 {

    static boolean isPrime(int num) {

        if (num < 2) return false;

        for (int i = 2; i * i <= num; i++) {

            if (num % i == 0) return false;
        }

        return true;
    }

    static void separatePrimeAndNonPrime(int[] arr) {

        int n = arr.length;

        int prime = 0;
        int nonPrime = 0;

        for (int i = 0; i < n; i++) {

            if (isPrime(arr[i])) prime++;
            else nonPrime++;
        }

        int[] primeArray = new int[prime];
        int[] nonPrimeArray = new int[nonPrime];

        int p1 = 0;
        int p2 = 0;

        for (int i = 0; i < n; i++) {

            if (isPrime(arr[i])) primeArray[p1++] = arr[i];
            else nonPrimeArray[p2++] = arr[i];

        }


        System.out.println(Arrays.toString(primeArray));
        System.out.println(Arrays.toString(nonPrimeArray));
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        separatePrimeAndNonPrime(arr);


    }
}

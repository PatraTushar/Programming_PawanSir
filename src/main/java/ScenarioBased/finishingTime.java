package ScenarioBased;

import java.util.Arrays;

public class finishingTime {

    static int[] sort(int[] runners) {

        int n = runners.length;

        int[] res = new int[n];
        int p = 0;

        for (int i = 0; i < n; i++) {

            int min = Integer.MAX_VALUE;
            int idx = -1;

            for (int j = 0; j < n; j++) {


                if (runners[j] < min) {

                    min = runners[j];
                    idx = j;

                }


            }

            res[p++] = min;
            runners[idx] = Integer.MAX_VALUE;
        }

        return res;
    }

    public static void main(String[] args) {

        int[] runners = {58, 49, 62, 51};
        int[] ans=sort(runners);
        System.out.println(Arrays.toString(ans));
    }
}

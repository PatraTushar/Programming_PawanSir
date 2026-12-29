package ScenarioBased;

import java.util.Arrays;

public class coachDivide {

    static void divide(int[] team) {

        int n = team.length;
        int half=n/2;

        int[] team1 = new int[half];
        int[] team2 = new int[half];

        for (int i = 0; i < n; i++) {

            if (i < half) team1[i] = team[i];

            else team2[i-half] = team[i];
        }

        System.out.println(Arrays.toString(team1));
        System.out.println(Arrays.toString(team2));
    }

    public static void main(String[] args) {

        int[] team = {10, 20, 30, 40, 50, 60};
        divide(team);
    }
}

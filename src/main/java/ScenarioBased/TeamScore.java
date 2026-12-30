package ScenarioBased;

public class TeamScore {

    static boolean isValidToken(int num) {

        if (num < 2) return false;

        for (int i = 2; i * i <= num; i++) {

            if (num % i == 0) return false;
        }

        return true;

    }


    static int primeTokens(int[] tokens) {

        int n = tokens.length;
        int score = 0;

        for (int i = 0; i < n; i++) {

            if (isValidToken(tokens[i])) score += tokens[i];
        }

        return score;
    }

    public static void main(String[] args) {

        int[] tokens = {4, 7, 10, 11, 13, 20};
        System.out.println(primeTokens(tokens));
    }
}

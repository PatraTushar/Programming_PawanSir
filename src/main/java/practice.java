public class practice {

    static int sort(int num) {


        int res = 0;

        for (int i = 0; i <= 9; i++) {

            int actualNum = num;

            while (actualNum > 0) {

                int lastDigit = actualNum % 10;

                if (lastDigit == i) {

                    res = res * 10 + lastDigit;


                }

                actualNum /= 10;
            }


        }

        return res;


    }

    public static void main(String[] args) {

        System.out.println(sort(914245));

    }
}

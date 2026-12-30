package ScenarioBased;

public class CardDrawn {


    static int playersMultiplier(int[] cards) {

        int evenCards = 1;

        for (int card : cards) {

            if (card % 2 == 0) evenCards *= card;
        }

        return evenCards;
    }


    public static void main(String[] args) {

        int[] cards = {3, 2, 5, 4, 7, 6};
        System.out.println(playersMultiplier(cards));

    }
}

package ScenarioBased;

public class GiftShop {

    static int combination(int[] choices) {

        int totalCombination = 1;

        for (int choice : choices) {

            totalCombination *= choice;
        }

        return totalCombination;
    }

    public static void main(String[] args) {

        int[] choices={2,3,4};
        System.out.println(combination(choices));
    }
}

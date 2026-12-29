package ScenarioBased;

public class ShopkeeperRecords {

    static int totalEarning(int[] sales) {

        int earning = 0;

        for (int amount : sales) {

            earning += amount;


        }

        return earning;
    }

    public static void main(String[] args) {

        int[] sales = {200, 450, 300, 150};
        System.out.println(totalEarning(sales));


    }
}

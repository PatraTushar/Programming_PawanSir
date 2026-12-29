package ScenarioBased;

public class MallCount {

    static int couponSum(int[] coupons) {

        int sum = 0;

        for (int coupon : coupons) {

            if (coupon % 2 == 0) sum += coupon;
        }

        return sum;
    }

    public static void main(String[] args) {

        int[] coupons = {11, 24, 35, 42, 50};
        System.out.println(couponSum(coupons));
    }
}

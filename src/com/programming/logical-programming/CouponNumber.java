
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class CouponNumber {

    public static int getRandomCoupon(int n) {
        Random random = new Random();
        return random.nextInt(n);
    }

    public static int collectCoupons(int n) {
        Set<Integer> distinctCoupons = new HashSet<>();
        int count = 0;

        while (distinctCoupons.size() < n) {
            int coupon = getRandomCoupon(n);
            distinctCoupons.add(coupon);
            count++;
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter number of distinct coupons: ");
        int n = sc.nextInt();

        // Process
        int totalRandomNumbers = collectCoupons(n);

        // Output
        System.out.println("Total random numbers needed: " + totalRandomNumbers);
    }
}


import java.util.Scanner;

public class StockBuySell {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 2) {
            System.out.println("Maximum profit: 0");
            return;
        }

        int minPrice = sc.nextInt();
        int maxProfit = 0;
        for (int i = 1; i < n; i++) {
            int price = sc.nextInt();
            maxProfit = Math.max(maxProfit, price - minPrice);
            minPrice = Math.min(minPrice, price);
        }
        System.out.println("Maximum profit: " + maxProfit);
    }
}

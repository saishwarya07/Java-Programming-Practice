import java.util.Scanner;

public class MaximumSubarraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Array must contain at least one element");
            return;
        }

        int first = sc.nextInt();
        int currentSum = first;
        int maxSum = first;

        for (int i = 1; i < n; i++) {
            int value = sc.nextInt();
            currentSum = Math.max(value, currentSum + value);
            maxSum = Math.max(maxSum, currentSum);
        }
        System.out.println("Maximum subarray sum: " + maxSum);
    }
}

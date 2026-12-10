import java.util.Arrays;
import java.util.Scanner;

public class MoveZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int next = 0;
        for (int value : arr) {
            if (value != 0) arr[next++] = value;
        }
        while (next < n) arr[next++] = 0;

        System.out.println(Arrays.toString(arr));
    }
}

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class FindDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();

        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            if (!seen.add(value)) {
                duplicates.add(value);
            }
        }
        System.out.println(duplicates.isEmpty() ? "No duplicates" : duplicates);
    }
}

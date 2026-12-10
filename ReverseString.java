import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        StringBuilder reversed = new StringBuilder(s).reverse();
        System.out.println(reversed);
    }
}

import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        int a = sc.nextInt();

        int limit = (a % 2 == 0) ? a - 1 : a;

        boolean first = true;
        for (int i = 1; i <= limit; i += 2) {
            if (!first) {
                System.out.print(", ");
            }
            System.out.print(i);
            first = false;
        }
    }
}

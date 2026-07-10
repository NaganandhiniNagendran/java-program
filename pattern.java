import java.util.*;

public class pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int n = 0;
        if (sc.hasNextInt()) {
            n = sc.nextInt();
        }

        int num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num);
                if (j < i) System.out.print(" ");
                num++;
            }
            System.out.println();
        }

        sc.close();
    }
}
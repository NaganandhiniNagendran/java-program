
import java.util.Scanner;

public class pooojaaa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.print(Math.max(a+b,(Math.max(b+c,c+a)))-Math.min(a,Math.min(b,c)));
    }
}

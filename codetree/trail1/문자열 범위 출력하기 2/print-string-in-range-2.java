
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] s = sc.nextLine().split("");
        int t = sc.nextInt();

        int len = s.length - 1;

        while (t > 0 && len >= 0) {
            System.out.print(s[len]);
            len--;
            t--;
        }
    }
}


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        while (s.length() > 1) {
            int t = sc.nextInt();

            if (t >= s.length()) {
                s = s.substring(0, s.length() - 1);
            } else {
                s = s.substring(0, t) + s.substring(t + 1);
            }

            System.out.println(s);
        }
    }
}

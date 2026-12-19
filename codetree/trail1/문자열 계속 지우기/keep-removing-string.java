
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String A = sc.next();
        String B = sc.next();

        while (true) {
            boolean check = false;

            for (int i = 0; i <= A.length() - B.length(); i++) {
                if (A.substring(i, i + B.length()).equals(B)) {
                    A = A.substring(0, i) + A.substring(i + B.length());
                    check = true;
                    break;
                }
            }

            if (!check) {
                break;
            }
        }

        System.out.println(A);
    }
}

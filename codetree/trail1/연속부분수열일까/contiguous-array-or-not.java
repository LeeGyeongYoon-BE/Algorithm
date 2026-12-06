
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n_1 = sc.nextInt();
        int n_2 = sc.nextInt();

        int[] a = new int[n_1];
        int[] b = new int[n_2];

        for (int i = 0; i < n_1; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n_2; i++) {
            b[i] = sc.nextInt();
        }

        String ans = "No";

        for (int i = 0; i < n_1; i++) {

            if (a[i] == b[0]) {

                if (i + n_2 > n_1) {
                    continue;
                }

                boolean check = true;

                for (int j = 0; j < n_2; j++) {
                    if (a[i + j] != b[j]) {
                        check = false;
                        break;
                    }
                }

                if (check) {
                    ans = "Yes";
                    break;
                }
            }
        }

        System.out.println(ans);
    }
}

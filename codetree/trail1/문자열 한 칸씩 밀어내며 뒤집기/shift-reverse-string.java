import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] s = sc.nextLine().split(" ");
        
        int len = s[0].length();
        int t = Integer.parseInt(s[1]);

        while (t-- > 0) {
            int q = sc.nextInt();
            if (q == 1) {
                s[0] = s[0].substring(1, len) + s[0].substring(0, 1);
                System.out.println(s[0]);
            } else if (q == 2) {
                s[0] = s[0].substring(len - 1, len) + s[0].substring(0, len - 1);
                System.out.println(s[0]);
            } else if (q == 3) {
                s[0] = new StringBuilder(s[0]).reverse().toString();
                System.out.println(s[0]);
            }
        }

    }
}

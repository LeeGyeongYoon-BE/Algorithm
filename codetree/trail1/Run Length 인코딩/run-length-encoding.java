import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        String[] s = sc.nextLine().split("");
        int cnt = 1;
        sb.append(s[0]);
        for (int i = 1; i < s.length; i++) {
            String target = s[i];
            if (target.equals(s[i - 1])) {
                cnt++;
            } else {
                sb.append(cnt);
                sb.append(target);
                cnt = 1;
            }

        }
        sb.append(cnt);

        System.out.println(sb.length());
        System.out.println(sb);
    }
}
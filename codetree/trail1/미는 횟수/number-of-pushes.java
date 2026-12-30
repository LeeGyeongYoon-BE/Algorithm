import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.next();
        String b = sc.next();

        int count = 0;

        while (count < a.length()) {
            if (a.equals(b)) {
                System.out.println(count);
                return;
            }

            // 마지막 문자를 맨 앞으로 이동
            a = a.charAt(a.length() - 1) + a.substring(0, a.length() - 1);

            count++;
        }

        System.out.println(-1);
    }
}
import java.util.Scanner;
public class Main {
    public static int sum(int n) {
        int result = 0;

        while (n > 0) {
            result += n % 10;
            n /= 10;
        }

        return result;
    }
    public static boolean isPrime(int num) {
        int cnt = 0;
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                cnt++;
            }
        }
        if (cnt == 1) {
            return true;
        } else {
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        // Please write your code here.

        int ans = 0;

        for (int i = a; i <= b; i++) {
            if (isPrime(i)) {
                if (sum(i) % 2 == 0) {
                    ans++;
                }
            }
        }

        System.out.println(ans);
    }
}
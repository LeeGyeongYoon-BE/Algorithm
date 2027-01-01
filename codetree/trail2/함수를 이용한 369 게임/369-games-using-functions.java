import java.util.Scanner;

public class Main {

    public static boolean check(int n) {

        // 3의 배수인지 확인
        if (n % 3 == 0) {
            return true;
        }

        // 숫자에 3, 6, 9가 포함되어 있는지 확인
        while (n > 0) {
            int num = n % 10;

            if (num == 3 || num == 6 || num == 9) {
                return true;
            }

            n /= 10;
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int count = 0;

        for (int i = a; i <= b; i++) {
            if (check(i)) {
                count++;
            }
        }

        System.out.println(count);
    }
}
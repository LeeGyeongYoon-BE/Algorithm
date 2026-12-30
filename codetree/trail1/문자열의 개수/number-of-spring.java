import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] arr = new String[100];
        int count = 0;

        while (true) {
            String s = sc.next();

            if (s.equals("0")) {
                break;
            }

            arr[count] = s;
            count++;
        }

        // 전체 개수 먼저 출력
        System.out.println(count);

        // 홀수 번째 문자열 출력
        for (int i = 0; i < count; i++) {
            if (i % 2 == 0) {
                System.out.println(arr[i]);
            }
        }
    }
}
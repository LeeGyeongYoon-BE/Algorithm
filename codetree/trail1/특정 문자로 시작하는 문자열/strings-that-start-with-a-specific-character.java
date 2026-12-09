import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();
        String[] sArr = new String[n];
        for (int i = 0; i < n; i++) {
            sArr[i] = sc.nextLine();
        }
        String target = sc.nextLine();
        int cnt = 0;
        double total = 0;
        for (int i = 0; i < n; i++) {
            if (sArr[i].substring(0, 1).equals(target)) {
                cnt++;
                total += sArr[i].length();
            }
        }
        System.out.printf("%d %.2f", cnt, total / cnt);
    }
}
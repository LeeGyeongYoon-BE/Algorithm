import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int cnt = 0;
        int k = 1;
        while (true) {
            if (cnt == 2) {
                break;
            }
            if (n * k % 5 == 0) {
                cnt++;
            }
            System.out.print(n * k + " ");
            k++;
        }
    }
}
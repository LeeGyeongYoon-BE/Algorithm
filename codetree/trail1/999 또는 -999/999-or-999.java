import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        Scanner sc = new Scanner(System.in);

        while (true) {
            int a = sc.nextInt();
            if (a == 999 || a == -999) {
                break;
            }
            if (a > max) {
                max = a;
            }
            if (a < min) {
                min = a;
            }
        }

        System.out.println(max + " " + min);
    }
}
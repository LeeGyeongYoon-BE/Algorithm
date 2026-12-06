import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        while (true) {
            int a = sc.nextInt();
            if (a == 0) {
                break;
            }

            if (a % 2 != 0) {
                System.out.print(a + 3 + " ");
            } else {
                System.out.print(a / 2 + " ");
            }
        }
    }
}
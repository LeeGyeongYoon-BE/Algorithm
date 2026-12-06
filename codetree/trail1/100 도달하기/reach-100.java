import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int first = 1;
        int second = n;

        System.out.print(first + " " + second + " ");

        while (true) {
            int third = first + second;
            System.out.print(third + " ");

            if (third >= 100) {
                break;
            }
            first = second;
            second = third;
        }
    }
}
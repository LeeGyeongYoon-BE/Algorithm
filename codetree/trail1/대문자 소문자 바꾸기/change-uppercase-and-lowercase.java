import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        char[] arr = sc.nextLine().toCharArray();

        for (int i = 0; i < arr.length; i++) {
            if (65 <= arr[i] && arr[i] <= 90) {
                System.out.print((char) (arr[i] + 32));
            } else {
                System.out.print((char) (arr[i] - 32));
            }
        }
    }
}
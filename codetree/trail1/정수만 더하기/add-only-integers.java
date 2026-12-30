import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        char[] arr = sc.nextLine().toCharArray();

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (48 <= arr[i] && arr[i] <= 57) {
                sum += arr[i] - 48;
            }
        }
        System.out.println(sum);
    }
}
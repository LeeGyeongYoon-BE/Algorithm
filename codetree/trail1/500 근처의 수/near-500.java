import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[10];

        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }

        int min_up_500 = Integer.MAX_VALUE;
        int max_down_500 = -1;

        for (int i = 0; i < 10; i++) {
            if (arr[i] > 500 && arr[i] < min_up_500) {
                min_up_500 = arr[i];
            } 
            if (arr[i] < 500 && arr[i] > max_down_500) {
                max_down_500 = arr[i];
            }
        }
        System.out.println(max_down_500 + " " + min_up_500);
    }
}
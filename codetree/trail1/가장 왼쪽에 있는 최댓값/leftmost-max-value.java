import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = -1;
        int idx = n;
        while (true) {
            for (int i = 0; i < idx; i++) {
                if (arr[i] > max) {
                    max = arr[i];
                }
            }
            for (int i = 0; i < idx; i++) {
                if (max == arr[i]) {
                    System.out.print(i + 1 + " ");
                    idx = i;
                    max = -1;
                    break;
                }
            }
            if (idx == 0) {
                break;
            }
            
        }
    }
}
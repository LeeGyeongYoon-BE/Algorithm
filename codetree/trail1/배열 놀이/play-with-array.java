import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int q = sc.nextInt();
        int[] arr= new int[n + 1];

        for (int i = 1; i <= n; i++) {
            arr[i] = sc.nextInt();
        }
        while (q-- > 0) {
            int k = sc.nextInt();
            if (k == 1) {
                System.out.println(arr[sc.nextInt()]);
            } else if (k == 2) {
                int idx = 0;
                int target = sc.nextInt();
                for (int i = 1; i <= n; i++) {
                    if (arr[i] == target) {
                        idx = i;
                        break;
                    }
                }
                System.out.println(idx);
            } else {
                int s = sc.nextInt();
                int e = sc.nextInt();
                for (int j = s; j <= e; j++) {
                    System.out.print(arr[j] + " ");
                }
                System.out.println();
            }
        }

    }
}
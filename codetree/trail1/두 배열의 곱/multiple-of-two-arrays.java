import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        int[][] arr_1 = new int[3][3];
        int[][] arr_2 = new int[3][3];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr_1[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr_2[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr_1[i][j] * arr_2[i][j] + " ");
            }
            System.out.println();
        }
    }
}
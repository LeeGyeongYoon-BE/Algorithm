import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        double[][] arr = new double[2][4];

        Scanner sc = new Scanner(System.in);

        double sum = 0;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 4; j++) {
                double a = sc.nextDouble();
                arr[i][j] = a;
                sum += a;
            }
        }

        for (int i = 0; i < 2; i++) {
            double ssum = 0;
            for (int j = 0; j < 4; j++) {
                ssum += arr[i][j];
            }
            System.out.printf("%.1f ", ssum / 4);
        }
        System.out.println();

        for (int j = 0; j < 4; j++) {
            double ssum = 0;
            for (int i = 0; i < 2; i++) {
                ssum += arr[i][j];
            }
            System.out.printf("%.1f ", ssum / 2);
        }
        System.out.println();

        System.out.printf("%.1f", sum / 8);
    }
}
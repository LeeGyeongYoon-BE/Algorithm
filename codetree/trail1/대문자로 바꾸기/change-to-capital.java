import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String[][] cArr = new String[5][3];
        for (int i = 0; i < 5; i++) {
            cArr[i] = sc.nextLine().split(" ");
        }
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(cArr[i][j].toUpperCase() + " ");
            }
            System.out.println();
        }
    }
}
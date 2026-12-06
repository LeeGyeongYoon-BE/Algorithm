import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        char[] cArr = {'L', 'E', 'B', 'R', 'O', 'S'};

        Scanner sc = new Scanner(System.in);

        char c = sc.nextLine().charAt(0);

        int idx = -1;

        for (int i = 0; i < 6; i++) {
            if (cArr[i] == c) {
                idx = i;
            }
        }
        if (idx == -1) {
            System.out.println("None");
        } else {
            System.out.println(idx);
        }
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        char[] cArr = sc.nextLine().toCharArray();

        for (int i = 0; i < cArr.length; i++) {
            if (65 <= cArr[i] && cArr[i] <= 90) {
                System.out.print((char) (cArr[i] + 32));
            } else if (97 <= cArr[i] && cArr[i] <= 122) {
                System.out.print(cArr[i]);
            } else if (48 <= cArr[i] && cArr[i] <= 57) {
                System.out.print(cArr[i]);
            }
        }
    }
}
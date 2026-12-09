import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String[] sArr = sc.nextLine().split(" ");
        for (int i = 0; i < sArr.length; i++) {
            if (i % 2 == 0) {
                System.out.println(sArr[i]);
            }
        }
    }
}
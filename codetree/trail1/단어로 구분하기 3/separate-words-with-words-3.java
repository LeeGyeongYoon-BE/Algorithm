import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String[] sArr = sc.nextLine().split(" ");

        for (int i = sArr.length - 1; i >= 0; i--) {
            System.out.println(sArr[i]);
        }
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String[] sArr = sc.nextLine().split(" ");

        int ans = 0;
        for (int i = 0; i < sArr.length; i++) {
            ans += sArr[i].length();
        }
        System.out.println(ans);
    }
}
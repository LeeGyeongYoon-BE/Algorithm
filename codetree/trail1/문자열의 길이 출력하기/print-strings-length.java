import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        
        int ans = 0;

        for (int i = 0; i < 2; i++) {
            String s = sc.nextLine();
            ans += s.length();
        }
        System.out.println(ans);
    }
}
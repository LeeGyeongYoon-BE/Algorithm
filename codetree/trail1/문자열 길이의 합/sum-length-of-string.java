import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        int len = 0;
        int ans = 0;
        while (n-- > 0){
            String s = sc.nextLine();
            len += s.length();
            if (s.substring(0, 1).equals("a")) {
                ans++;
            }
        }
        System.out.println(len + " " + ans);
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String[] s = sc.nextLine().split("");

        String a = s[0];
        String b = s[1];
        for (int i = 0; i < s.length; i++) {
            if (s[i].equals(b)) {
                s[i] = a;
            }
        }

        for (int i = 0; i < s.length; i++) {
            System.out.print(s[i]);
        }
    }
}
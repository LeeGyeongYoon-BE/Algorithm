import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String[] s1 = sc.nextLine().split(" ");
        String[] s2 = sc.nextLine().split(" ");

        for (int i = 0; i < s1.length; i++) {
            System.out.print(s1[i]);
        }
        for (int i = 0; i < s2.length; i++) {
            System.out.print(s2[i]);
        }
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String[] s = sc.nextLine().split(" ");

        System.out.println(s[0].substring(0, 2) + s[1].substring(2));
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        System.out.print(s.substring(0, 1));
        System.out.print(s.substring(2, s.length() - 2));
        System.out.print(s.substring(s.length() - 1));
    }
}
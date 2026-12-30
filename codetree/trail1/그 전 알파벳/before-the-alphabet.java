import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        char c = sc.nextLine().charAt(0);

        if (c - 1 < 97) {
            System.out.println('z');
        } else {
            System.out.println((char) (c - 1));
        }
    }
}
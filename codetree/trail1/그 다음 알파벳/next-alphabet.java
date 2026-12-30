import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        char c = sc.nextLine().charAt(0);

        if ((int)c + 1 > 122) {
            System.out.println('a');
        } else {
            System.out.println((char) (c + 1));
        }
    }
}
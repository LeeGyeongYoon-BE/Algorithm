import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String[] s = sc.nextLine().split(" ");

        if (s[0].indexOf(s[1]) == -1) {
            System.out.println("No");
        } else {
            System.out.println(s[0].indexOf(s[1]));
        }
    }
}
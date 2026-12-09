import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String[] s = sc.nextLine().split(" ");

        if (s[0].length() == s[1].length()) {
            System.out.println("same");
        } else if (s[0].length() > s[1].length()){
            System.out.println(s[0] + " " + s[0].length());
        } else {
            System.out.println(s[1] + " " + s[1].length());
        }
    }
}
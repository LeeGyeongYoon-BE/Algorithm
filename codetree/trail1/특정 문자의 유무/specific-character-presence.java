import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        if (s.contains("ee")) {
            System.out.print("Yes ");
        } else {
            System.out.print("No ");
        }

        if (s.contains("ab")){
            System.out.print("Yes");
        } else {
            System.out.print("No");
        }
    }
}
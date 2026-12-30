
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.next();
        String b = sc.next();

        String num1 = "";
        String num2 = "";

        for (int i = 0; i < a.length(); i++) {
            if (Character.isDigit(a.charAt(i))) {
                num1 += a.charAt(i);
            } else {
                break;
            }
        }

        for (int i = 0; i < b.length(); i++) {
            if (Character.isDigit(b.charAt(i))) {
                num2 += b.charAt(i);
            } else {
                break;
            }
        }

        int result = Integer.parseInt(num1) + Integer.parseInt(num2);

        System.out.println(result);
    }
}

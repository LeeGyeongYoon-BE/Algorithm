import java.util.Scanner;
public class Main {

    static int calculator(int i, char c, int j) {
        if (c == '+') {
            return i + j;
        } else if (c == '-') {
            return i - j;
        } else if (c == '*') {
            return i * j;
        } else if (c == '/') {
            return i / j;
        } else {
            return Integer.MIN_VALUE;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        char o = sc.next().charAt(0);
        int c = sc.nextInt();
        
        int ans = calculator(a, o, c);

        if (ans == Integer.MIN_VALUE) {
            System.out.println("False");
        } else {
            System.out.println(a + " " + o + " " + c + " = " + ans);
        }
    }
}
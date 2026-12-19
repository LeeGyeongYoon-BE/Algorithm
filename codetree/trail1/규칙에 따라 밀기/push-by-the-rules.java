import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String[] q = sc.nextLine().split("");
        int len = s.length();
        for (int i = 0; i < q.length; i++) {
            if (q[i].equals("L")) {
                s = s.substring(1, len) + s.substring(0, 1);
            } else {
                s = s.substring(len - 1, len) + s.substring(0, len - 1);
            }
        }
        System.out.println(s);
    }
}


        


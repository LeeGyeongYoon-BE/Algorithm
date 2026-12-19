import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine();
        String[] sArr = sc.nextLine().split(" ");

        String s = "";
        for (int i = 0; i < sArr.length; i++) {
            s += sArr[i];
        }

        for (int i = 0; i < s.length(); i++) {
            if (i % 5 == 0 && i != 0) {
                System.out.println();
            }
            System.out.print(s.substring(i, i + 1));
        }
        
    }
}
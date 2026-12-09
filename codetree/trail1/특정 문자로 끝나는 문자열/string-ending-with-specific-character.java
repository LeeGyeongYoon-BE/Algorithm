import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String[] sArr = new String[10];
        for (int i = 0; i < 10; i++) {
            sArr[i] = sc.nextLine();
        }
        String target = sc.nextLine();

        int a = -1;
        for (int i = 0; i < 10; i++) {
            if (sArr[i].substring(sArr[i].length() - 1).equals(target)){
                System.out.println(sArr[i]);
                a++;
            }
        }
        if (a == -1) {
            System.out.println("None");
        }
    }
}
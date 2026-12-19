import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String[] s = sc.nextLine().split(" ");
        int q = Integer.parseInt(s[1]);
        String[] sArr = s[0].split("");

        while (q-- > 0) {
            int t = sc.nextInt();
            if (t == 1) {
                int a = sc.nextInt();
                int b = sc.nextInt();

                String tmp = sArr[a - 1];
                sArr[a - 1] = sArr[b - 1];
                sArr[b - 1] = tmp;
            } else {
                String[] z = sc.nextLine().split(" ");
                for (int j = 0; j < sArr.length; j++) {
                    if (sArr[j].equals(z[1])) {
                        sArr[j] = z[2];
                    }
                }
            }
            for (int i = 0; i < sArr.length; i++) {
                System.out.print(sArr[i]);
            }
            System.out.println();
        }
    }
}
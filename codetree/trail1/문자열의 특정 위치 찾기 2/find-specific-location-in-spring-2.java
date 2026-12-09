import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        String[] fruit = {"apple", "banana", "grape", "blueberry", "orange"};

        Scanner sc = new Scanner(System.in);
        String target = sc.nextLine();
        int ans = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 2; j <= 3; j++) {
                if (fruit[i].substring(j, j + 1).equals(target)) {
                    System.out.println(fruit[i]);
                    ans++;
                    break;
                }
            }
        }
        System.out.println(ans);
    }
}
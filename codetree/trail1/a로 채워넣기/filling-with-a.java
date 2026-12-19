import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        char[] arr = s.toCharArray();

        arr[1] = 'a';
        arr[arr.length - 2] = 'a';

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }

    }
}
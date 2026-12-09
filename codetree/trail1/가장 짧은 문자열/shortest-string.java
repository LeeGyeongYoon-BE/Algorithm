import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String a = sc.nextLine();
        String b = sc.nextLine();
        String c = sc.nextLine();

        int[] arr = new int[3];
        arr[0] = a.length();
        arr[1] = b.length();
        arr[2] = c.length();

        Arrays.sort(arr);

        System.out.println(arr[2] - arr[0]);
    }
}
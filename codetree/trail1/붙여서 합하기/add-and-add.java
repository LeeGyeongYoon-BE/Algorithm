import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String[] arr = sc.nextLine().split(" ");

        System.out.println(Integer.parseInt(arr[0] + arr[1]) + Integer.parseInt((arr[1] + arr[0])));
    }
}
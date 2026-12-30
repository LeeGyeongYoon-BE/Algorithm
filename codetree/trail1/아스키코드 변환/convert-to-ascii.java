import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String[] arr = sc.nextLine().split(" ");

        System.out.print((int) arr[0].charAt(0) + " ");
        System.out.println((char) Integer.parseInt(arr[1]));
    }
}
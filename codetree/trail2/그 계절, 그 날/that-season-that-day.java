import java.util.Scanner;

public class Main {

    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else if (year % 4 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static String getSeason(int y, int m, int d) {
        int[] days = {0, 31, 28, 31, 30, 31, 30,
                         31, 31, 30, 31, 30, 31};

        if (isLeapYear(y)) {
            days[2] = 29;
        }

        if (m < 1 || m > 12) {
            return "-1";
        }

        if (d < 1 || d > days[m]) {
            return "-1";
        }

        if (m >= 3 && m <= 5) {
            return "Spring";
        } else if (m >= 6 && m <= 8) {
            return "Summer";
        } else if (m >= 9 && m <= 11) {
            return "Fall";
        } else {
            return "Winter";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int y = sc.nextInt();
        int m = sc.nextInt();
        int d = sc.nextInt();

        System.out.println(getSeason(y, m, d));
    }
}
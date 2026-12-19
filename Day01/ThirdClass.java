import java.util.Scanner;

public class ThirdClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int[] daysInMonth = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        // Check leap year
        if ((year % 400 == 0) ||
            (year % 4 == 0 && year % 100 != 0)) {
            daysInMonth[1] = 29;
        }

        // Calculate next date
        day++;

        if (day > daysInMonth[month - 1]) {
            day = 1;
            month++;
        }

        if (month > 12) {
            month = 1;
            year++;
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n",
                          day, month, year);

        sc.close();
    }
}

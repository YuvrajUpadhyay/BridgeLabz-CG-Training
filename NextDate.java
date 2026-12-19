import java.util.Scanner;

public class NextDate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter date (DD-MM-YYYY): ");
        String date = sc.nextLine();

        String[] parts = date.split("-");

        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        boolean isLeapYear = (year % 400 == 0) ||
                             (year % 4 == 0 && year % 100 != 0);

        int[] daysInMonth = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        if (isLeapYear) {
            daysInMonth[1] = 29;
        }

        if (year < 1 || month < 1 || month > 12 ||
            day < 1 || day > daysInMonth[month - 1]) {
            System.out.println("Invalid Date");
            return;
        }

        day++;

        if (day > daysInMonth[month - 1]) {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n",
                          day, month, year);
    }
}

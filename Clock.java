import java.util.Scanner;
public class Clock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter time (HH:MM): ");
        String time = sc.nextLine();

        String[] parts = time.split(":");

        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
            System.out.println("Invalid Time");
            sc.close();
            return;
        }

        double hourAngle = (hour % 12) * 30 + minute * 0.5;

        double minuteAngle = minute * 6;

        double angle = Math.abs(hourAngle - minuteAngle);

        angle = Math.min(angle, 360 - angle);

        System.out.println("Smaller Hand Angle at " + time
                           + " -> " + angle + " degrees");

    }
}
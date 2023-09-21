import java.util.Scanner;

public class NoonSnooze {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many minutes have elapased since 12:00pm? ");
        int snooze = input.nextInt();

        int hours = (snooze / 60) + 12;
        int minutes = snooze % 60;

        String am_pm;

        if (hours % 24 < 12) {
            am_pm = "am";
        } else {
            am_pm = "pm";
        }

        if (hours > 12 && hours % 2 != 0) {
            hours = hours % 12;
        } else {
            hours = hours / 2;
        }

        if (snooze > 0) {
            if (minutes < 10) {
                System.out.println(hours + ":0" + minutes + am_pm);
            } else {
                System.out.println(hours + ":" + minutes + am_pm);
            }
        } else {
            System.out.println("No negative values are allowed");
        }

        input.close();
    }    
}

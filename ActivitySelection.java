import java.util.*;

public class ActivitySelection {
static Scanner sc = new Scanner(System.in);
    static class Activity {

        int start, finish;

        Activity(int start, int finish) {
            this.start = start;
            this.finish = finish;
        }
    }

    public static void run() {

       

        System.out.println("\n--- Field Repair Team Scheduling (Greedy) ---");

        System.out.print("Enter number of repair activities: ");
        int n = sc.nextInt();

        Activity[] activities = new Activity[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nActivity " + (i + 1));

            System.out.print("Start Time: ");
            int start = sc.nextInt();

            System.out.print("Finish Time: ");
            int finish = sc.nextInt();

            activities[i] = new Activity(start, finish);
        }

        Arrays.sort(activities, Comparator.comparingInt(a -> a.finish));

        System.out.println("\nSelected Repair Activities:");

        int count = 0;
        int lastFinish = -1;

        for (Activity a : activities) {

            if (a.start >= lastFinish) {

                System.out.println(
                        "Start Time: " + a.start +
                        "  Finish Time: " + a.finish);

                lastFinish = a.finish;
                count++;
            }
        }

        System.out.println("\nTotal Scheduled Activities: " + count);
    }
}
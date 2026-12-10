
import java.util.Scanner;

public class Lab10 {
    static Scanner sc = new Scanner(System.in);

    static String[] names = {"Product 1", "Product 2", "Product 3"};

    static int[] stock = {10, 15, 20};
    static int[] opening = {10, 15, 20};
    static int[] reorder = {5, 5, 5};
    static int[] price = {100, 50, 25};

    static int[][] received = new int[3][7];
    static int[][] demand = new int[3][7];
    static int[][] sold = new int[3][7];
    static int[][] closing = new int[3][7];
    static int[][] lost = new int[3][7];

    static int[] totalSold = new int[3];
    static int[] totalLost = new int[3];
    static int[] revenue = new int[3];
    static int[] dailyRevenue = new int[7];

    static int input(String msg, int min, int max) {
        while (true) {
            System.out.print(msg);
            if (sc.hasNextInt()) {
                int n = sc.nextInt();
                if (n >= min && n <= max)
                    return n;
            } else {
                sc.next();
            }
            System.out.println("Invalid input! Try again.");
        }
    }

    static void processWeek() {
        for (int d = 0; d < 7; d++) {
            System.out.println("\nDAY " + (d + 1));

            for (int p = 0; p < 3; p++) {
                received[p][d] = input(names[p] + " delivery: ", 0, 1000);
                demand[p][d] = input(names[p] + " customer demand: ", 0, 1000);

                int available = stock[p] + received[p][d];

                sold[p][d] = Math.min(demand[p][d], available);
                lost[p][d] = demand[p][d] - sold[p][d];

                closing[p][d] = available - sold[p][d];
                stock[p] = closing[p][d];

                totalSold[p] += sold[p][d];
                totalLost[p] += lost[p][d];

                revenue[p] += sold[p][d] * price[p];
                dailyRevenue[d] += sold[p][d] * price[p];
            }
        }
    }

    static void displayReport() {
        System.out.println("\nPRODUCT SUMMARY");

        for (int p = 0; p < 3; p++) {
            System.out.println("\n" + names[p]);
            System.out.println("Units sold: " + totalSold[p]);
            System.out.println("Lost units: " + totalLost[p]);
            System.out.println("Revenue: PHP " + revenue[p]);
            System.out.println("Final stock: " + stock[p]);

            if (stock[p] <= reorder[p])
                System.out.println("LOW STOCK ALERT!");
        }

        int highest = dailyRevenue[0];

        System.out.println("\nDAILY REVENUE");

        for (int d = 0; d < 7; d++) {
            System.out.println("Day " + (d + 1) + ": PHP " + dailyRevenue[d]);

            if (dailyRevenue[d] > highest)
                highest = dailyRevenue[d];
        }

        System.out.println("Highest daily revenue: PHP " + highest);
        System.out.print("Day(s): ");

        for (int d = 0; d < 7; d++) {
            if (dailyRevenue[d] == highest)
                System.out.print((d + 1) + " ");
        }

        System.out.println("\n\nSTOCK VERIFICATION");

        for (int p = 0; p < 3; p++) {
            int deliveries = 0;

            for (int d = 0; d < 7; d++)
                deliveries += received[p][d];

            System.out.println(names[p] + ": "
                    + opening[p] + " + " + deliveries
                    + " - " + totalSold[p] + " = " + stock[p]);
        }
    }

    public static void main(String[] args) {
        processWeek();
        displayReport();
        sc.close();
    }
}

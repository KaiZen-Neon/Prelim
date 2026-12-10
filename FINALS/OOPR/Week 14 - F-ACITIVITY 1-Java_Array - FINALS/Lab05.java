
import java.util.Scanner;

public class Lab05 {
    static Scanner sc = new Scanner(System.in);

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

    static void analyze(int[][] temp) {
        int highest = -20;

        for (int r = 0; r < 3; r++) {
            int total = 0;

            for (int c = 0; c < 4; c++) {
                total += temp[r][c];

                if (temp[r][c] > highest)
                    highest = temp[r][c];
            }

            System.out.printf("Sensor %d average: %.2f%n", r + 1, total / 4.0);
        }

        System.out.println("\nREADINGS ABOVE 35");

        boolean alert = false;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 4; c++) {
                if (temp[r][c] > 35) {
                    System.out.println("Sensor " + (r + 1) + ", Period "
                            + (c + 1) + ": " + temp[r][c]);
                    alert = true;
                }
            }
        }

        if (!alert)
            System.out.println("No alerts.");

        System.out.println("\nHighest temperature: " + highest);
        System.out.println("Location(s):");

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 4; c++) {
                if (temp[r][c] == highest)
                    System.out.println("Sensor " + (r + 1) + ", Period " + (c + 1));
            }
        }
    }

    public static void main(String[] args) {
        int[][] temp = new int[3][4];

        for (int r = 0; r < 3; r++) {
            System.out.println("\nSensor " + (r + 1));

            for (int c = 0; c < 4; c++) {
                temp[r][c] = input("Period " + (c + 1) + " temperature: ", -20, 60);
            }
        }

        analyze(temp);
        sc.close();
    }
}

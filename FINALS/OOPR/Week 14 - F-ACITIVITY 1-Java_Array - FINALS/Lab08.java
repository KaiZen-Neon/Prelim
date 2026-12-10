
import java.util.Scanner;

public class Lab08 {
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

    static void analyze(int[][] marks, double[] average,
                        double[] subjectAvg, int n) {

        for (int i = 0; i < n; i++) {
            int total = 0;
            boolean qualified = true;

            for (int j = 0; j < 4; j++) {
                total += marks[i][j];
                subjectAvg[j] += marks[i][j];

                if (marks[i][j] < 60)
                    qualified = false;
            }

            average[i] = total / 4.0;

            if (average[i] < 75)
                qualified = false;

            System.out.printf("Student %d average: %.2f%n",
                    i + 1, average[i]);

            System.out.println(qualified ? "Qualified" : "Not Qualified");
        }

        for (int j = 0; j < 4; j++)
            subjectAvg[j] /= n;
    }

    static void ranking(double[] average, int[] order, int n) {
        // Manual sorting of index array.
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (average[order[j]] > average[order[i]]) {
                    int temp = order[i];
                    order[i] = order[j];
                    order[j] = temp;
                }
            }
        }

        System.out.println("\nSTUDENT RANKING");

        int rank = 1;

        for (int i = 0; i < n; i++) {
            if (i > 0 && average[order[i]] != average[order[i - 1]])
                rank = i + 1;

            System.out.printf("Rank %d - Student %d: %.2f%n",
                    rank, order[i] + 1, average[order[i]]);
        }
    }

    public static void main(String[] args) {
        int n = input("Number of students (2-10): ", 2, 10);

        int[][] marks = new int[n][4];
        double[] average = new double[n];
        double[] subjectAvg = new double[4];
        int[] order = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nSTUDENT " + (i + 1));

            for (int j = 0; j < 4; j++) {
                marks[i][j] = input("Subject " + (j + 1) + " score: ", 0, 100);
            }

            order[i] = i;
        }

        System.out.println("\nSTUDENT RESULTS");
        analyze(marks, average, subjectAvg, n);

        double lowest = subjectAvg[0];

        for (int j = 1; j < 4; j++) {
            if (subjectAvg[j] < lowest)
                lowest = subjectAvg[j];
        }

        System.out.println("\nSUBJECT AVERAGES");

        for (int j = 0; j < 4; j++) {
            System.out.printf("Subject %d: %.2f%n", j + 1, subjectAvg[j]);

            if (subjectAvg[j] == lowest)
                System.out.println("Lowest subject average!");
        }

        ranking(average, order, n);

        sc.close();
    }
}

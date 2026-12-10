
import java.util.Scanner;

public class Lab03 {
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

    static void calculate(int[][] sales) {
        int[] branch = new int[3];
        int[] day = new int[5];
        int grandTotal = 0, highest = 0;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 5; c++) {
                branch[r] += sales[r][c];
                day[c] += sales[r][c];
                grandTotal += sales[r][c];
            }

            if (branch[r] > highest)
                highest = branch[r];
        }

        System.out.println("\nBRANCH TOTALS");
        for (int i = 0; i < 3; i++)
            System.out.println("Branch " + (i + 1) + ": " + branch[i]);

        System.out.println("\nDAY TOTALS");
        for (int i = 0; i < 5; i++)
            System.out.println("Day " + (i + 1) + ": " + day[i]);

        System.out.println("Grand Total: " + grandTotal);
        System.out.println("Highest Branch Total: " + highest);

        for (int i = 0; i < 3; i++) {
            if (branch[i] == highest)
                System.out.println("Branch " + (i + 1) + " has the highest sales.");
        }
    }

    public static void main(String[] args) {
        int[][] sales = new int[3][5];

        for (int r = 0; r < 3; r++) {
            System.out.println("\nBranch " + (r + 1));

            for (int c = 0; c < 5; c++) {
                sales[r][c] = input("Day " + (c + 1) + " sales: ", 0, 1000000);
            }
        }

        calculate(sales);
        sc.close();
    }
}

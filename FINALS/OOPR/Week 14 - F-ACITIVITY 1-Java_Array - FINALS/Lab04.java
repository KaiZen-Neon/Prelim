
import java.util.Scanner;

public class Lab04 {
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

    static int available(int[][] seats) {
        int count = 0;

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 5; c++) {
                if (seats[r][c] == 0)
                    count++;
            }
        }
        return count;
    }

    static void display(int[][] seats) {
        System.out.println("\nSEAT STATUS (0 = Available, 1 = Booked)");

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 5; c++)
                System.out.print(seats[r][c] + " ");
            System.out.println();
        }

        System.out.println("Available seats: " + available(seats));
    }

    public static void main(String[] args) {
        int[][] seats = new int[4][5];
        int choice;

        do {
            System.out.println("\n1. Book Seat");
            System.out.println("2. Cancel Seat");
            System.out.println("3. Display Seats");
            System.out.println("4. Exit");

            choice = input("Choice: ", 1, 4);

            if (choice == 1 || choice == 2) {
                int row = input("Enter row (1-4): ", 1, 4) - 1;
                int col = input("Enter column (1-5): ", 1, 5) - 1;

                if (choice == 1) {
                    if (seats[row][col] == 1) {
                        System.out.println("Seat already booked!");
                    } else {
                        seats[row][col] = 1;
                        System.out.println("Seat booked successfully!");
                    }
                } else {
                    if (seats[row][col] == 0) {
                        System.out.println("Seat is already available!");
                    } else {
                        seats[row][col] = 0;
                        System.out.println("Booking cancelled!");
                    }
                }

                System.out.println("Available seats: " + available(seats));
            } else if (choice == 3) {
                display(seats);
            }

        } while (choice != 4);

        System.out.println("Program ended.");
        sc.close();
    }
}

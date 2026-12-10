
import java.util.Scanner;

public class Lab09 {
    static Scanner sc = new Scanner(System.in);

    static int[][] seats = new int[5][8];
    static int nextID = 1;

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

    static void display() {
        int available = 0;

        System.out.println("\nTHEATER SEATS (0 = Available)");

        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 8; c++) {
                System.out.print(seats[r][c] + "\t");

                if (seats[r][c] == 0)
                    available++;
            }
            System.out.println();
        }

        System.out.println("Available seats: " + available);
    }

    static void book() {
        int size = input("Group size (1-8): ", 1, 8);

        int foundRow = -1;
        int foundCol = -1;

        for (int r = 0; r < 5 && foundRow == -1; r++) {
            for (int c = 0; c <= 8 - size; c++) {
                boolean free = true;

                for (int k = 0; k < size; k++) {
                    if (seats[r][c + k] != 0)
                        free = false;
                }

                if (free) {
                    foundRow = r;
                    foundCol = c;
                    break;
                }
            }
        }

        if (foundRow == -1) {
            System.out.println("No consecutive seats available!");
        } else {
            for (int k = 0; k < size; k++)
                seats[foundRow][foundCol + k] = nextID;

            System.out.println("Booking successful!");
            System.out.println("Booking ID: " + nextID);
            System.out.println("Row: " + (foundRow + 1));

            nextID++;
        }
    }

    static void cancel() {
        int id = input("Enter booking ID: ", 1, Integer.MAX_VALUE);
        boolean found = false;

        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 8; c++) {
                if (seats[r][c] == id) {
                    seats[r][c] = 0;
                    found = true;
                }
            }
        }

        if (found)
            System.out.println("Booking cancelled!");
        else
            System.out.println("Booking ID not found or already cancelled!");
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n1. Book Group");
            System.out.println("2. Cancel Booking");
            System.out.println("3. Display Seats");
            System.out.println("4. Exit");

            choice = input("Choice: ", 1, 4);

            if (choice == 1)
                book();
            else if (choice == 2)
                cancel();
            else if (choice == 3)
                display();

            if (choice == 1 || choice == 2)
                display();

        } while (choice != 4);

        System.out.println("Program ended.");
        sc.close();
    }
}

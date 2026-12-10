
import java.util.Scanner;

public class Lab07 {
    static Scanner sc = new Scanner(System.in);

    static int[][] stock = {
        {20, 30, 40, 50},
        {15, 25, 35, 45},
        {10, 20, 30, 40}
    };

    static int[][] history = new int[50][4];
    static int count = 0;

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

    static void displayStock() {
        System.out.println("\nWAREHOUSE STOCK");

        for (int r = 0; r < 3; r++) {
            System.out.print("Warehouse " + (r + 1) + ": ");

            for (int c = 0; c < 4; c++)
                System.out.print(stock[r][c] + " ");

            System.out.println();
        }

        System.out.println("\nPRODUCT TOTALS");

        for (int c = 0; c < 4; c++) {
            int total = 0;

            for (int r = 0; r < 3; r++)
                total += stock[r][c];

            System.out.println("Product " + (c + 1) + ": " + total);
        }
    }

    static void transfer() {
        int from = input("Source warehouse (1-3): ", 1, 3) - 1;
        int to = input("Destination warehouse (1-3): ", 1, 3) - 1;
        int product = input("Product (1-4): ", 1, 4) - 1;
        int qty = input("Quantity: ", 1, 1000);

        if (from == to) {
            System.out.println("Warehouses must be different!");
        } else if (count == 50) {
            System.out.println("Transfer history is full!");
        } else if (stock[from][product] < qty) {
            System.out.println("Not enough stock!");
        } else if (stock[to][product] + qty > 1000) {
            System.out.println("Destination capacity exceeded!");
        } else {
            stock[from][product] -= qty;
            stock[to][product] += qty;

            history[count][0] = from + 1;
            history[count][1] = to + 1;
            history[count][2] = product + 1;
            history[count][3] = qty;

            count++;

            System.out.println("Transfer successful!");
            System.out.println("Total stock remains unchanged.");
        }
    }

    static void displayHistory() {
        System.out.println("\nTRANSFER HISTORY");

        if (count == 0) {
            System.out.println("No transfers yet.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println("From W" + history[i][0]
                    + " to W" + history[i][1]
                    + " | Product " + history[i][2]
                    + " | Quantity " + history[i][3]);
        }
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n1. Transfer Stock");
            System.out.println("2. Display Stock");
            System.out.println("3. Show History");
            System.out.println("4. Exit");

            choice = input("Choice: ", 1, 4);

            if (choice == 1)
                transfer();
            else if (choice == 2)
                displayStock();
            else if (choice == 3)
                displayHistory();

        } while (choice != 4);

        System.out.println("Program ended.");
        sc.close();
    }
}

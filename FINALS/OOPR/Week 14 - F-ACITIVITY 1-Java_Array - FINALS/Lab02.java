
import java.util.Scanner;

public class Lab02 {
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

    static void report(String[] names, int[] stock, int[] reorder, int[] target) {
        int totalStock = 0, totalOrder = 0;

        System.out.println("\nREORDER REPORT");

        for (int i = 0; i < names.length; i++) {
            totalStock += stock[i];

            if (stock[i] <= reorder[i]) {
                int order = target[i] - stock[i];
                System.out.println(names[i] + ": Order " + order + " units");
                totalOrder += order;
            } else {
                System.out.println(names[i] + ": Stock is sufficient");
            }
        }

        System.out.println("Total units in stock: " + totalStock);
        System.out.println("Total suggested order: " + totalOrder);
    }

    public static void main(String[] args) {
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] stock = new int[4];
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};

        for (int i = 0; i < 4; i++) {
            stock[i] = input("Enter stock of " + names[i] + ": ", 0, 10000);
        }

        report(names, stock, reorder, target);
        sc.close();
    }
}

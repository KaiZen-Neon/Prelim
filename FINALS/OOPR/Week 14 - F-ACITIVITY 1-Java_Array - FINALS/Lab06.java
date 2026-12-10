
import java.util.Scanner;

public class Lab06 {
    static Scanner sc = new Scanner(System.in);

    static String[] names = {"USB", "Notebook", "Pen", "Folder"};
    static int[] prices = {350, 200, 20, 15};
    static int[] stock = {10, 10, 20, 20};
    static int[] cart = new int[4];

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

    static int subtotal() {
        int total = 0;

        for (int i = 0; i < 4; i++)
            total += cart[i] * prices[i];

        return total;
    }

    static void displayCart() {
        System.out.println("\nSHOPPING CART");

        for (int i = 0; i < 4; i++) {
            System.out.println(names[i] + " x " + cart[i]
                    + " = PHP " + (cart[i] * prices[i]));
        }

        System.out.println("Subtotal: PHP " + subtotal());
    }

    static void addItem() {
        for (int i = 0; i < 4; i++) {
            System.out.println((i + 1) + ". " + names[i]
                    + " - PHP " + prices[i] + " (Stock: " + stock[i] + ")");
        }

        int item = input("Select item (1-4): ", 1, 4) - 1;
        int qty = input("Enter quantity: ", 1, 10000);

        if (cart[item] + qty > stock[item]) {
            System.out.println("Not enough stock!");
        } else {
            cart[item] += qty;
            System.out.println("Item added!");
        }
    }

    static void removeItem() {
        int item = input("Select item (1-4): ", 1, 4) - 1;

        if (cart[item] == 0) {
            System.out.println("Item is not in cart.");
            return;
        }

        int qty = input("Quantity to remove: ", 1, cart[item]);
        cart[item] -= qty;

        System.out.println("Item removed!");
    }

    static boolean checkout() {
        int sub = subtotal();

        if (sub == 0) {
            System.out.println("Cart is empty!");
            return false;
        }

        // Amounts are calculated in centavos.
        int subCentavos = sub * 100;
        int discount = sub >= 1000 ? subCentavos / 10 : 0;
        int total = subCentavos - discount;

        System.out.println("Subtotal: PHP " + sub);
        System.out.printf("Discount: PHP %.2f%n", discount / 100.0);
        System.out.printf("Total: PHP %.2f%n", total / 100.0);

        int cash = input("Enter cash payment: ", 0, 100000000);

        if (cash * 100 < total) {
            System.out.println("Insufficient payment!");
            return false;
        }

        for (int i = 0; i < 4; i++)
            stock[i] -= cart[i];

        System.out.println("\nRECEIPT");

        for (int i = 0; i < 4; i++) {
            if (cart[i] > 0)
                System.out.println(names[i] + " x " + cart[i]
                        + " = PHP " + (cart[i] * prices[i]));
        }

        System.out.printf("Total: PHP %.2f%n", total / 100.0);
        System.out.printf("Change: PHP %.2f%n", (cash * 100 - total) / 100.0);

        return true;
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n1. Add Item");
            System.out.println("2. Remove Item");
            System.out.println("3. View Cart");
            System.out.println("4. Pay");
            System.out.println("5. Cancel");

            choice = input("Choice: ", 1, 5);

            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    removeItem();
                    break;
                case 3:
                    displayCart();
                    break;
                case 4:
                    if (checkout()) {
                        System.out.println("Payment successful!");
                        sc.close();
                        return;
                    }
                    break;
                case 5:
                    System.out.println("Transaction cancelled. Stock unchanged.");
                    break;
            }

        } while (choice != 5);

        sc.close();
    }
}

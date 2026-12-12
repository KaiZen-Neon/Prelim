
import java.util.ArrayList;

abstract class LibraryItem {
    private String itemId;
    private String title;
    private int daysOverdue;

    public LibraryItem(String itemId, String title, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        setDaysOverdue(daysOverdue);
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysOverdue() {
        return daysOverdue;
    }

    public void setDaysOverdue(int days) {
        if (days < 0) {
            throw new IllegalArgumentException("Days cannot be negative.");
        }

        daysOverdue = days;
    }

    public abstract double calculateLateFee();
}

class Book extends LibraryItem {
    private double rate = 5;

    public Book(String id, String title, int days) {
        super(id, title, days);
    }

    @Override
    public double calculateLateFee() {
        return rate * getDaysOverdue();
    }
}

class Magazine extends LibraryItem {
    private double rate = 3;

    public Magazine(String id, String title, int days) {
        super(id, title, days);
    }

    @Override
    public double calculateLateFee() {
        return Math.min(rate * getDaysOverdue(), 30);
    }
}

class DVD extends LibraryItem {
    private double rate = 10;

    public DVD(String id, String title, int days) {
        super(id, title, days);
    }

    @Override
    public double calculateLateFee() {
        return rate * getDaysOverdue();
    }
}

public class LibraryLateFeeSystem {
    public static void main(String[] args) {
        ArrayList<LibraryItem> items = new ArrayList<>();

        items.add(new Book("B101", "Book", 4));
        items.add(new Magazine("M101", "Magazine", 12));
        items.add(new DVD("D101", "DVD", 0));

        double total = 0;
        int count = 0;

        for (LibraryItem item : items) {
            double fee = item.calculateLateFee();

            System.out.printf("%s (%d days): PHP %.2f%n",
                    item.getTitle(), item.getDaysOverdue(), fee);

            total += fee;

            if (fee > 0) {
                count++;
            }
        }

        System.out.printf("Total: PHP %.2f across %d items%n", total, count);
    }
}

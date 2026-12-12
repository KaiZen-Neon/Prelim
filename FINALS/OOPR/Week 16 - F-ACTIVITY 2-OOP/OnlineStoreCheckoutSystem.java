
import java.util.ArrayList;

abstract class Product {
    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double unitPrice, int quantity) {
        if (unitPrice < 0 || quantity < 1) {
            throw new IllegalArgumentException("Invalid product details.");
        }

        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBaseSubtotal() {
        return unitPrice * quantity;
    }

    public abstract double calculateSubtotal();
}

class RegularProduct extends Product {
    public RegularProduct(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal();
    }
}

class DiscountedProduct extends Product {
    private double discount;

    public DiscountedProduct(String name, double price, int quantity, double discount) {
        super(name, price, quantity);

        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Invalid discount.");
        }

        this.discount = discount;
    }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal() * (1 - discount / 100);
    }
}

class BundleProduct extends Product {
    public BundleProduct(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    @Override
    public double calculateSubtotal() {
        int groups = getQuantity() / 3;
        int remaining = getQuantity() % 3;

        return (groups * 2 + remaining) * getUnitPrice();
    }
}

public class OnlineStoreCheckoutSystem {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();

        products.add(new RegularProduct("Regular", 100, 2));
        products.add(new DiscountedProduct("Discounted", 200, 3, 10));
        products.add(new BundleProduct("Bundle", 50, 7));

        double total = 0;

        for (Product p : products) {
            double subtotal = p.calculateSubtotal();

            System.out.printf("%s (%d × PHP %.2f): PHP %.2f%n",
                    p.getName(), p.getQuantity(),
                    p.getUnitPrice(), subtotal);

            total += subtotal;
        }

        System.out.printf("Grand total: PHP %.2f%n", total);
    }
}

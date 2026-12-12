
abstract class UtilityAccount {
    private String accountNumber;
    private String accountHolder;

    public UtilityAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public abstract double calculateBill();
}

class ElectricityAccount extends UtilityAccount {
    private double usage;

    public ElectricityAccount(String number, String holder, double usage) {
        super(number, holder);

        if (usage < 0) {
            throw new IllegalArgumentException("Usage cannot be negative.");
        }

        this.usage = usage;
    }

    @Override
    public double calculateBill() {
        if (usage <= 100) {
            return usage * 10;
        }

        return 100 * 10 + (usage - 100) * 15;
    }

    public double getUsage() {
        return usage;
    }
}

class WaterAccount extends UtilityAccount {
    private double usage;

    public WaterAccount(String number, String holder, double usage) {
        super(number, holder);

        if (usage < 0) {
            throw new IllegalArgumentException("Usage cannot be negative.");
        }

        this.usage = usage;
    }

    @Override
    public double calculateBill() {
        if (usage <= 10) {
            return usage * 20;
        }

        return 10 * 20 + (usage - 10) * 35;
    }

    public double getUsage() {
        return usage;
    }
}

class InternetAccount extends UtilityAccount {
    private double usage;

    public InternetAccount(String number, String holder, double usage) {
        super(number, holder);

        if (usage < 0) {
            throw new IllegalArgumentException("Usage cannot be negative.");
        }

        this.usage = usage;
    }

    @Override
    public double calculateBill() {
        return 999 + Math.max(0, usage - 100) * 10;
    }

    public double getUsage() {
        return usage;
    }
}

public class CampusUtilityBillingSystem {
    public static void main(String[] args) {
        UtilityAccount[] accounts = {
            new ElectricityAccount("E101", "Ana", 120),
            new WaterAccount("W101", "Ben", 15),
            new InternetAccount("I101", "Leo", 120)
        };

        String[] types = {"Electricity", "Water", "Internet"};

        double highest = 0;
        String highestType = "";

        for (int i = 0; i < accounts.length; i++) {
            double bill = accounts[i].calculateBill();

            System.out.printf("%s: PHP %,.2f%n", types[i], bill);

            if (bill > highest) {
                highest = bill;
                highestType = types[i];
            }
        }

        System.out.printf("Highest bill: %s, PHP %,.2f%n",
                highestType, highest);
    }
}

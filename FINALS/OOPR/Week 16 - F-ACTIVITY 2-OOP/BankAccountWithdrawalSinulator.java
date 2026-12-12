
abstract class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Negative balance is not allowed.");
        }

        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    protected boolean debit(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }

    public abstract boolean withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    public SavingsAccount(String number, double balance) {
        super(number, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || getBalance() - amount < 500) {
            return false;
        }

        return debit(amount);
    }
}

class CheckingAccount extends BankAccount {
    private double fee = 20;

    public CheckingAccount(String number, double balance) {
        super(number, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || getBalance() < amount + fee) {
            return false;
        }

        return debit(amount + fee);
    }
}

public class BankAccountWithdrawalSinulator {
    public static void main(String[] args) {
        BankAccount[] accounts = {
            new SavingsAccount("S101", 1000),
            new CheckingAccount("C101", 1000)
        };

        String[] types = {"Savings", "Checking"};

        for (int i = 0; i < accounts.length; i++) {
            BankAccount account = accounts[i];

            account.withdraw(400);
            double first = account.getBalance();

            account.withdraw(200);
            double second = account.getBalance();

            System.out.printf("%s: PHP %.2f after the first attempt | PHP %.2f after the second%n",
                    types[i], first, second);
        }
    }
}

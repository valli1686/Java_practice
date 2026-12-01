interface Transaction {
    void deposit(double amount);
    boolean withdraw(double amount);
}

interface Interest {
    double calculateInterest();
}

abstract class BankAccount implements Transaction {

    private final int accountNumber;
    private String holderName;
    private double balance;

    private static int nextId = 1001;
    private static int accountCount = 0;

    BankAccount(String holderName, double balance) {
        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Invalid balance");
        }

        this.accountNumber = nextId++;
        this.holderName = holderName;
        this.balance = balance;
        accountCount++;
    }

    BankAccount(String holderName) {
        this(holderName, 0);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public static int getAccountCount() {
        return accountCount;
    }

    @Override
    public final void deposit(double amount) {
        if (Double.isFinite(amount) && amount > 0
                && Double.isFinite(balance + amount)) {
            balance += amount;
        } else {
            System.out.println("Invalid deposit");
        }
    }

    @Override
    public final boolean withdraw(double amount) {
        if (Double.isFinite(amount) && amount > 0
                && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    abstract String getAccountType();

    @Override
    public String toString() {
        return accountNumber + " | " + holderName
                + " | " + getAccountType()
                + " | Balance: " + balance;
    }
}

class SavingsAccount extends BankAccount implements Interest {

    SavingsAccount(String name, double balance) {
        super(name, balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * 0.04;
    }

    @Override
    String getAccountType() {
        return "Savings";
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(String name, double balance) {
        super(name, balance);
    }

    @Override
    String getAccountType() {
        return "Current";
    }
}

class TransactionReceipt {

    void generate(String message) {
        System.out.println("Receipt: " + message);
    }
}

class BankService {

    // Composition
    private final TransactionReceipt receipt =
            new TransactionReceipt();

    void transfer(BankAccount sender,
                  BankAccount receiver, double amount) {

        if (sender == null || receiver == null
                || sender == receiver
                || !Double.isFinite(amount)
                || amount <= 0
                || !Double.isFinite(receiver.getBalance() + amount)) {

            receipt.generate("Invalid transaction");
            return;
        }

        if (sender.withdraw(amount)) {
            receiver.deposit(amount);
            receipt.generate("Transferred " + amount);
        } else {
            receipt.generate("Insufficient balance");
        }
    }

    // Method overloading
    void transfer(BankAccount sender, BankAccount receiver,
                  double amount, String remarks) {

        System.out.println("Remarks: " + remarks);
        transfer(sender, receiver, amount);
    }

    void displayAccount(BankAccount account) {

        System.out.println(account);

        // Safe downcasting to an interface
        if (account instanceof Interest) {
            Interest interest = (Interest) account;

            System.out.println("Annual Interest: "
                    + interest.calculateInterest());
        }
    }
}

public class BankingManagementSystem {

    public static void main(String[] args) {

        // Upcasting
        BankAccount a1 = new SavingsAccount("Ravi", 20000);
        BankAccount a2 = new CurrentAccount("Priya", 10000);

        BankService bank = new BankService();

        bank.transfer(a1, a2, 5000, "Personal transfer");

        bank.transfer(a1, a2, 50000);

        bank.transfer(a1, a1, 1000);

        System.out.println("\nAccount Details:");

        BankAccount[] accounts = {a1, a2};

        for (BankAccount account : accounts) {
            bank.displayAccount(account);
        }

        System.out.println("\nTotal Accounts: "
                + BankAccount.getAccountCount());
    }
}
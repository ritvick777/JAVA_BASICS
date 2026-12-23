class Bank {
    private String name;
    private double balance;

    // Constructor
    Bank(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    // Getter
    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited: " + amount);
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Bank b = new Bank("Ritvick", 25000);

        System.out.println("Account Holder: " + b.getName());
        System.out.println("Initial Balance: " + b.getBalance());

        b.deposit(6999);
        b.withdraw(8520);

        System.out.println("Final Balance: " + b.getBalance());
    }
}


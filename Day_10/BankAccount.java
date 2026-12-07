
class BankAccount {
    int accountNumber;
    String accountHolder;
    double balance;

    BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }

    void displayBalance() {
        System.out.println(accountHolder + " Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(101, "Anil", 5000);
        BankAccount b2 = new BankAccount(102, "Bhavana", 8000);

        b1.deposit(2000);
        b1.withdraw(1000);
        b1.displayBalance();
        b2.displayBalance();
    }
}

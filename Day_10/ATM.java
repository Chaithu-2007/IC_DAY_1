
class ATM {
    private int accountNumber;
    private int pin;
    private double balance;

    ATM(int accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    boolean verifyPIN(int enteredPin) {
        return pin == enteredPin;
    }

    void withdraw(int enteredPin, double amount) {
        if (verifyPIN(enteredPin)) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawal successful");
            } else {
                System.out.println("Invalid amount or insufficient balance");
            }
        } else {
            System.out.println("Invalid PIN");
        }
    }

    void checkBalance(int enteredPin) {
        if (verifyPIN(enteredPin)) {
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Invalid PIN");
        }
    }

    public static void main(String[] args) {
        ATM a = new ATM(101, 1234, 10000);

        a.withdraw(1234, 2000);
        a.checkBalance(1234);
    }
}

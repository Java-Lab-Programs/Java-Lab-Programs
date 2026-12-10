// Program 13: Digital Wallet - custom exception, try/catch/finally
public class DigitalWallet {
    private double balance;

    DigitalWallet(double balance) {
        this.balance = balance;
    }

    void deposit(double amt) {
        if (amt <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }
        balance += amt;
        System.out.println("Deposited Rs." + amt + " | Balance: Rs." + balance);
    }

    void withdraw(double amt) throws InsufficientFundsException {
        if (amt > balance) {
            throw new InsufficientFundsException("Insufficient funds! Balance: Rs." + balance
                    + ", Requested: Rs." + amt);
        }
        balance -= amt;
        System.out.println("Withdrew Rs." + amt + " | Balance: Rs." + balance);
    }

    public static void main(String[] args) {
        DigitalWallet w = new DigitalWallet(1000);
        double[] withdrawals = {300, 2000};
        w.deposit(500);
        for (double amt : withdrawals) {
            try {
                w.withdraw(amt);
            } catch (InsufficientFundsException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Transaction closed safely.\n");
            }
        }
    }
}

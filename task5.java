import java.util.ArrayList;
import java.util.List;

public class task5 {

    static class Account {
        private int balance;
        private List<String> transactionHistory;

        // Constructor
        public Account(int initialBalance) {
            this.balance = initialBalance;
            this.transactionHistory = new ArrayList<>();
            transactionHistory.add("Account created with balance: " + balance);
        }

        // Deposit method
        public void deposit(int amount) {
            if (amount < 1) {
                System.out.println("Invalid deposit amount");
                return;
            }
            balance += amount;
            System.out.println("Deposited: " + amount);
            transactionHistory.add("Deposited: " + amount + " | Balance: " + balance);
        }

        // Withdraw method
        public void withdraw(int amount) {
            if (amount > balance || amount < 1) {
                System.out.println("Invalid withdrawal amount");
                return;
            }
            balance -= amount;
            System.out.println("Withdrew: " + amount);
            transactionHistory.add("Withdrew: " + amount + " | Balance: " + balance);
        }

        // Show balance
        public void showBalance() {
            System.out.println("Current balance: " + balance);
        }

        // Show transaction history
        public void showTransactionHistory() {
            System.out.println("Transaction History:");
            for (String record : transactionHistory) {
                System.out.println(record);
            }
        }
    }

    public static void main(String[] args) {
        Account ac = new Account(500);
        ac.deposit(200);
        ac.withdraw(100);
        ac.withdraw(800);
        ac.deposit(-50);

        ac.showBalance();
        ac.showTransactionHistory();
    }
}

import java.util.ArrayList;
import java.util.List;

public class Account {
    private double balance;
    private List<Transaction> transactions;
    private String accountNumber;

    public Account(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void deposit(double amount) {
        balance += amount;
        Transaction txn = new Transaction("deposit", amount, this.accountNumber, "SYSTEM");
        transactions.add(txn);
    }

    public boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount;
        Transaction txn = new Transaction("withdraw", amount, this.accountNumber, "SELF");
        transactions.add(txn);
        return true;
    }

    public boolean transfer(Account receiver, double amount) {
        if (amount > balance) return false;
        balance -= amount;
        receiver.deposit(amount);
        Transaction txn = new Transaction("transfer", amount, this.accountNumber, receiver.getAccountNumber());
        transactions.add(txn);
        return true;
    }

    public boolean undoLastTransaction(BankSystem bankSystem) {
        if (transactions.isEmpty()) {
            System.out.println(" No transactions to undo.");
            return false;
        }

        Transaction lastTxn = transactions.get(transactions.size() - 1);

        switch (lastTxn.getType()) {
            case "withdraw":
                balance += lastTxn.getAmount();
                break;
            case "transfer":
                balance += lastTxn.getAmount();
                Account receiver = bankSystem.getAccount(lastTxn.getReceiverAccount());
                if (receiver != null) {
                    receiver.balance -= lastTxn.getAmount();
                }
                break;
            case "deposit":
                System.out.println(" Cannot undo a deposit.");
                return false;
        }

        transactions.remove(transactions.size() - 1);
        JSONParser.saveAccounts(bankSystem.getAccounts());
        JSONParser.saveTransactions(transactions);
        return true;
    }
}
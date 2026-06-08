import java.util.List;
import java.util.Map;

public class BankSystem {
    private Map<String, User> users;
    private Map<String, Account> accounts;
    private User currentUser;

    public BankSystem() {
        this.users = JSONParser.loadUsers();
        this.accounts = JSONParser.loadAccounts();

        for (User user : users.values()) {
            String accountNumber = user.getAccountNumber();
            if (!accounts.containsKey(accountNumber)) {
                accounts.put(accountNumber, new Account(accountNumber));
            }
        }

        List<Transaction> transactions = JSONParser.loadTransactions();
        for (Transaction txn : transactions) {
            Account account = accounts.get(txn.getSenderAccount());
            if (account != null) {
                account.getTransactions().add(txn);
            }
        }
    }

    public boolean signup(String username, String password) {
        if (users.containsKey(username)) return false;
        User newUser = new User(username, password);
        users.put(username, newUser);
        accounts.put(newUser.getAccountNumber(), new Account(newUser.getAccountNumber()));
        JSONParser.saveUsers(users);
        JSONParser.saveAccounts(accounts);
        return true;
    }

    public boolean login(String username, String password) {
        if (!users.containsKey(username)) return false;
        User user = users.get(username);
        if (!user.getPasswordHash().equals(User.hashPassword(password))) return false; // Use User.hashPassword
        currentUser = user;
        return true;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public Map<String, Account> getAccounts() {
        return accounts;
    }

    public boolean deposit(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null) return false;

        account.deposit(amount);
        JSONParser.saveAccounts(accounts);
        JSONParser.saveTransactions(account.getTransactions());
        return true;
    }

    public boolean withdraw(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            System.out.println(" Error: Your account does not exist. Please log in again.");
            return false;
        }
        if (amount > account.getBalance()) {
            System.out.println(" Error: Insufficient funds. You cannot withdraw more than your balance.");
            return false;
        }

        boolean success = account.withdraw(amount);
        if (success) {
            JSONParser.saveAccounts(accounts);
            JSONParser.saveTransactions(account.getTransactions());
            System.out.println(" Withdrawal successful!");
        } else {
            System.out.println(" Withdrawal failed. Please try again.");
        }
        return success;
    }

    public boolean transfer(String senderAccount, String receiverAccount, double amount) {
        Account sender = accounts.get(senderAccount);
        Account receiver = accounts.get(receiverAccount);

        if (sender == null) {
            System.out.println(" Error: Your account could not be found.");
            return false;
        }
        if (receiver == null) {
            System.out.println(" Error: The recipient's account is invalid.");
            return false;
        }
        if (amount > sender.getBalance()) {
            System.out.println(" Error: Insufficient funds.");
            return false;
        }

        boolean success = sender.transfer(receiver, amount);
        if (success) {
            JSONParser.saveAccounts(accounts);
            JSONParser.saveTransactions(sender.getTransactions());
            System.out.println(" Transfer successful!");
        } else {
            System.out.println(" Transfer failed.");
        }
        return success;
    }

    public User getUserByUsername(String username) {
        return users.get(username);
    }
}
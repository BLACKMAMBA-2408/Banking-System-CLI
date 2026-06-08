import java.io.*;
import java.util.*;

public class JSONParser {
    private static final String USERS_FILE = "users.json";
    private static final String ACCOUNTS_FILE = "accounts.json";
    private static final String TRANSACTIONS_FILE = "transactions.json";

    public static void saveUsers(Map<String, User> users) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USERS_FILE))) {
            for (User user : users.values()) {
                writer.write(user.getUsername() + "," + user.getPasswordHash() + "," + user.getAccountNumber());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Map<String, User> loadUsers() {
        Map<String, User> users = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    User user = new User(parts[0], parts[1], parts[2]); // ✅ Use correct constructor
                    users.put(parts[0], user);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }

    public static void saveAccounts(Map<String, Account> accounts) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ACCOUNTS_FILE))) {
            for (Map.Entry<String, Account> entry : accounts.entrySet()) {
                writer.write(entry.getKey() + "," + entry.getValue().getBalance());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Map<String, Account> loadAccounts() {
        Map<String, Account> accounts = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(ACCOUNTS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    Account account = new Account(parts[0]);
                    account.deposit(Double.parseDouble(parts[1]));
                    accounts.put(parts[0], account);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return accounts;
    }

    public static void saveTransactions(List<Transaction> transactions) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(TRANSACTIONS_FILE))) {
            for (Transaction txn : transactions) {
                writer.write(txn.getId() + "," + txn.getType() + "," + txn.getAmount() + "," + txn.getTimestamp() +
                        "," + txn.getSenderAccount() + "," + txn.getReceiverAccount());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Transaction> loadTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(TRANSACTIONS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    Transaction txn = new Transaction(Integer.parseInt(parts[0]), parts[1], Double.parseDouble(parts[2]),
                            new Date(Long.parseLong(parts[3])), parts[4], parts[5]);
                    transactions.add(txn);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return transactions;
    }
}
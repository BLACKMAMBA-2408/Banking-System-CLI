import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;

public class User {
    private String username;
    private String passwordHash;
    private String accountNumber;

    public User(String username, String password) {
        this.username = username;
        this.passwordHash = hashPassword(password);
        this.accountNumber = generateAccountNumber();
    }

    public User(String username, String passwordHash, String accountNumber) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.accountNumber = accountNumber;
    }

    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }

    private String generateAccountNumber() {
        return String.valueOf(10000000 + new Random().nextInt(90000000)); // Generates 8-digit account number
    }

    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public String getAccountNumber() { return accountNumber; }
}
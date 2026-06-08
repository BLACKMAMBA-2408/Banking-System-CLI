import java.util.Date;

public class Transaction {
    private static int idCounter = 1;
    private int id;
    private String type;
    private double amount;
    private Date timestamp;
    private String senderAccount;
    private String receiverAccount;

    public Transaction(String type, double amount, String senderAccount, String receiverAccount) {
        this.id = idCounter++;
        this.type = type;
        this.amount = amount;
        this.timestamp = new Date(); // Generates the current time
        this.senderAccount = senderAccount;
        this.receiverAccount = receiverAccount;
    }

    public Transaction(int id, String type, double amount, Date timestamp, String senderAccount, String receiverAccount) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.timestamp = timestamp;
        this.senderAccount = senderAccount;
        this.receiverAccount = receiverAccount;
    }

    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public long getTimestamp() {
        return timestamp.getTime();
    }

    public String getSenderAccount() {
        return senderAccount;
    }

    public String getReceiverAccount() {
        return receiverAccount;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", amount=" + amount +
                ", timestamp=" + timestamp +
                ", senderAccount='" + senderAccount + '\'' +
                ", receiverAccount='" + receiverAccount + '\'' +
                '}';
    }
}
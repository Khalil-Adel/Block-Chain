//Transaction: A simple transfer of coins within the system.
public class Transaction {
    public String sender;
    public String receiver;
    public double amount;
//Constructor to create a new transaction.
    public Transaction(String sender, String receiver, double amount) {
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
    }
//Convert transaction data to a stable string.
//helps produce stable hashes
    @Override
    public String toString() {
        return sender + ":" + receiver + ":" + amount;
    }
}

import java.util.Date;
import java.util.List;

//Block represents a block in the blockchain.
public class Block {
    public String hash;                                    // current hash of this block
    public String previousHash;                           // hash of previous block                     
    public List<Transaction> transactions;               // transactions stored in this block 
    public long timeStamp;                              // Block creation time
    public int nonce;                                  // A number that changes during mining until a suitable hash is found

    //Constructor to create a new block
    public Block(List<Transaction> transactions, String previousHash) {
        this.transactions = transactions;
        this.previousHash = previousHash;
        this.timeStamp = new Date().getTime();
        this.nonce = 0;
        this.hash = calculateHash();
    }

    //Convert all transactions into a single string
    private String transactionsAsString() {
        StringBuilder sb = new StringBuilder();
        for (Transaction tx : transactions) {
            sb.append(tx.toString()).append("|");
        }
        return sb.toString();
    }

    //Calculate the hash of the block using SHA-256
    public String calculateHash() {
        String data = previousHash + timeStamp + nonce + transactionsAsString();
        return StringUtil.applySha256(data);
    }

    //Proof of Work (Mining):Tries different nonce values until the hash starts with a specific number of zeros.
    public void mineBlock(int difficulty) {

          //Create a target string: 0000 if difficulty is 4
        String target = new String(new char[difficulty]).replace('\0', '0');

         // loop until nonce until the hash matches the target
        while (!hash.substring(0, difficulty).equals(target)) {
            nonce++;
            hash = calculateHash();
        }
        System.out.println(">>> Block Mined! Hash: " + hash);
    }
}

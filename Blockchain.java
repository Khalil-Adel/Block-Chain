import java.util.ArrayList;
import java.util.List;

 /*
  Blockchain Class
  Manages the chain of blocks and validates integrity.
 */

public class Blockchain {
    public List<Block> chain;                                    // the chain itself
    public List<Transaction> pendingTransactions;                // transactions waiting to be added to a block
    public int difficulty;                                       // Proof of Work difficulty (number of zeros)

    public Blockchain() {
        this.chain = new ArrayList<>();                  
        this.pendingTransactions = new ArrayList<>();   
        this.difficulty = 4;                          

        // Create the first block 
        createGenesisBlock(); 
    }

    /*
         Creates the first block in the chain (Genesis Block)
             It has no real previous hash, so previousHash is 0
    */
    private void createGenesisBlock() {
        List<Transaction> genesisTx = new ArrayList<>();
        genesisTx.add(new Transaction("System", "Admin", 0));

        Block genesis = new Block(genesisTx, "0");
        System.out.println("Mining Genesis Block...");
        genesis.mineBlock(difficulty);

        chain.add(genesis);
    }

    //Add a transaction to the pending list 
    public void addTransaction(Transaction tx) {
        pendingTransactions.add(tx);
    }

    //Mine all pending transactions into one new block and add it to the chain
    public void minePendingTransactions() {
        if (pendingTransactions.isEmpty()) {
            System.out.println("No pending transactions to mine.");
            return;
        }
        // Get last block's hash to link the chain
        Block lastBlock = chain.get(chain.size() - 1);

        // Create a new block with pending transactions
        Block newBlock = new Block(new ArrayList<>(pendingTransactions), lastBlock.hash);
        System.out.println("Mining block with " + pendingTransactions.size() + " transactions...");
        newBlock.mineBlock(difficulty);

        // Add mined block to the chain
        chain.add(newBlock);
       // Clear pending transactions 
        pendingTransactions.clear();
    }

    /*
      Validate the blockchain:
       1) current hash must match calculateHash()
       2) current previousHash must match previous block hash (chain linked)
       3) hash must satisfy Proof of Work requirement (mined correctly)

       @return true if valid, false if tampered
     */
    public boolean isChainValid() {
        String hashTarget = new String(new char[difficulty]).replace('\0', '0');

        for (int i = 1; i < chain.size(); i++) {
            Block currentBlock = chain.get(i);
            Block previousBlock = chain.get(i - 1);

             // Check if data changed
            if (!currentBlock.hash.equals(currentBlock.calculateHash())) {
                System.out.println("ERROR: Block " + i + " hash is invalid (Data Tampered)");
                return false;
            }
              // Check chain link  
            if (!currentBlock.previousHash.equals(previousBlock.hash)) {
                System.out.println("ERROR: Block " + i + " previous hash is invalid");
                return false;
            }
                // Check Proof of Work
            if (!currentBlock.hash.substring(0, difficulty).equals(hashTarget)) {
                System.out.println("ERROR: Block " + i + " not mined properly");
                return false;
            }
        }
        return true;
    }
}

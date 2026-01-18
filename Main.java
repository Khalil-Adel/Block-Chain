

/*
    Main class to test the blockchain:
        * create chain
        * add transactions
        * mine blocks
        * validate chain
        * tamper with data to prove validation detects it
 */

public class Main {
    public static void main(String[] args) {

        // Create a new blockchain
        Blockchain myCoin = new Blockchain();
        System.out.println("\n--- Blockchain Started ---");

        // Add transactions and mine them into a new block
        System.out.println("\nStep 1: Adding and Mining Transactions...");
        myCoin.addTransaction(new Transaction("Alice", "Bob", 50));
        myCoin.addTransaction(new Transaction("Bob", "Charlie", 10));
        myCoin.minePendingTransactions();

        // Validate chain 
        System.out.println("Is Chain Valid? " + myCoin.isChainValid());

        //  Tampering attempt: change a transaction amount after mining
        System.out.println("\nStep 2: Tampering Attack...");
        System.out.println("Hacker changing amount from 50 to 1000...");

        // Changing transaction data after mining
        myCoin.chain.get(1).transactions.get(0).amount = 1000;

        // Validate chain again
        System.out.println("Re-verifying Chain...");
        boolean isValid = myCoin.isChainValid();
        System.out.println("Is Chain Valid? " + isValid);
    }
}

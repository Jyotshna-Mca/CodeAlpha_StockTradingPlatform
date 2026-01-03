public class Transaction {
    String stockSymbol;   // Stock being bought or sold
    int quantity;         // Number of shares
    double pricePerShare; // Price at the time of transaction
    String type;          // "BUY" or "SELL"

    // Constructor
    public Transaction(String stockSymbol, int quantity, double pricePerShare, String type) {
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.pricePerShare = pricePerShare;
        this.type = type;
    }

    // Calculate total value of this transaction
    public double getTotalValue() {
        return quantity * pricePerShare;
    }

    // Display transaction info
    public void displayTransaction() {
        System.out.println(type + " | " + stockSymbol + " | Quantity: " + quantity + " | Price: $" + pricePerShare + " | Total: $" + getTotalValue());
    }
}

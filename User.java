import java.util.HashMap;
import java.util.Map;

public class User {
    String name;
    Map<String, Integer> portfolio; // Stock symbol -> quantity

    public User(String name) {
        this.name = name;
        this.portfolio = new HashMap<>();
    }

    public void buyStock(String symbol, int quantity) {
        portfolio.put(symbol, portfolio.getOrDefault(symbol, 0) + quantity);
    }
}

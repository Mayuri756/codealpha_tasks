package Java;
import java.util.HashMap;
import java.util.Map;

public class TradingPlatform {
    private Map<String, Stock> market;
    private User user;

    public TradingPlatform() {
        market = new HashMap<>();
    }

    public void addStock(Stock stock) {
        market.put(stock.getSymbol(), stock);
    }

    public void registerUser(User user) {
        this.user = user;
    }

    public void updateMarket() {
        for (Stock stock : market.values()) {
            stock.updatePrice();
        }
    }

    public void displayMarket() {
        System.out.println("Market Data:");
        for (Stock stock : market.values()) {
            System.out.printf("%s (%s): $%.2f\n", stock.getName(), stock.getSymbol(), stock.getPrice());
        }
    }

    public Map<String, Stock> getMarket() {
        return market;
    }

    public User getUser() {
        return user;
    }
}

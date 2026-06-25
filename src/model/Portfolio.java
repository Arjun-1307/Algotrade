package model;

import java.util.HashMap;
import java.util.Map;

public class Portfolio {

    private int traderId;
    private Map<String,Integer> holdings;

    public Portfolio() {
        this.traderId = -1;
        this.holdings = new HashMap<>();
    }

    public Portfolio(int traderId) {
        this.traderId = traderId;
        this.holdings = new HashMap<>();
    }

    public int getTraderId() {
        return traderId;
    }

    public void setTraderId(int traderId) {
        this.traderId = traderId;
    }

    public Map<String, Integer> getHoldings() {
        return holdings;
    }

    public void buyStock(
            String symbol,
            int quantity) {

        int newQty = holdings.getOrDefault(symbol, 0) + quantity;
        holdings.put(symbol, newQty);

        if (traderId != -1) {
            util.DataManager dataManager = new util.DataManager();
            dataManager.saveHolding(traderId, symbol, newQty);
        }
    }

    public void sellStock(
            String symbol,
            int quantity) {

        if(holdings.containsKey(symbol)) {

            int current =
                    holdings.get(symbol);

            int newQty = 0;
            if(current <= quantity) {

                holdings.remove(symbol);
            }

            else {

                newQty = current - quantity;
                holdings.put(
                        symbol,
                        newQty);
            }

            if (traderId != -1) {
                util.DataManager dataManager = new util.DataManager();
                if (newQty > 0) {
                    dataManager.saveHolding(traderId, symbol, newQty);
                } else {
                    dataManager.deleteHolding(traderId, symbol);
                }
            }
        }
    }

    public void displayPortfolio() {

        System.out.println(
                "\nPortfolio Holdings");

        for(Map.Entry<String,Integer>
                entry
                :
                holdings.entrySet()) {

            System.out.println(
                    entry.getKey()
                    +
                    " -> "
                    +
                    entry.getValue());
        }
    }
}
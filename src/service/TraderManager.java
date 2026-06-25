package service;

import model.Trader;
import util.DataManager;

import java.util.HashMap;
import java.util.Map;

public class TraderManager {

    private Map<Integer, Trader> traders;
    private DataManager dataManager;

    public TraderManager() {

        traders = new HashMap<>();
        dataManager = new DataManager();
    }

    public void addTrader(Trader trader) {

        traders.put(
                trader.getTraderId(),
                trader);

        dataManager.saveTrader(trader);
    }

    public void loadTrader(Trader trader) {
        traders.put(trader.getTraderId(), trader);
    }

    public Trader getTrader(int traderId) {

        return traders.get(traderId);
    }
    
    public int getTraderCount() {

        return traders.size();
    }

    public void displayTraders() {

        for (Trader trader : traders.values()) {

            System.out.println(trader);
        }
    }
}
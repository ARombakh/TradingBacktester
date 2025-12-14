/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tradingbacktester;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author artyom
 */
public class StockPriceHistory {
    private List<StockPrice> stockHistory = new ArrayList<>();
    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<StockPrice> getStockHistory() {
        return stockHistory;
    }

    public StockPriceHistory(String name) {
        this.name = name;
    }
    
    public boolean addStockPrice(StockPrice stockPrice) {
        // If we try to input the wrong name of the stock,
        // addition is unsuccessful
        if (!stockPrice.getStockName().equals(getName())) {
            System.out.println("Failed to add stock. Wrong name.");
            return false;
        }
        
        // If we try to input already existing timestamp,
        // addition is unsuccessful
        for (StockPrice stockPrice1 : stockHistory) {
            if (stockPrice1.getTimestamp() == stockPrice.getTimestamp()) {
                System.out.printf("New timestamp %s\n",
                                    stockPrice1.getTimestamp().toString());   // Debug
                System.out.printf("Add timestamp %s\n",
                                    stockPrice.getTimestamp().toString());   // Debug
                System.out.println("Failed to add stock. Timestamp exists.");
                return false;
            }
        }
        
        stockHistory.add(stockPrice);
        
        return true;
    }
    
    public StockPrice getStockPriceByIx(int index) {
        return getStockHistory().get(index);
    }
}

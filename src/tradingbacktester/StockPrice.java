/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tradingbacktester;

import java.time.LocalDateTime;


/**
 *
 * @author artyom
 */
public class StockPrice {
    private String stockName;
    private LocalDateTime timestamp;
    private double sell;
    private double buy;
    
    public StockPrice (String stockName, LocalDateTime timestamp,
                        double sell, double buy) {
        this.stockName = stockName;
        this.timestamp = timestamp;
        this.sell = sell;
        this.buy = buy;
    }

    public String getStockName() {
        return stockName;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public double getSell() {
        return sell;
    }

    public double getBuy() {
        return buy;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public void setSell(double sell) {
        this.sell = sell;
    }

    public void setBuy(double buy) {
        this.buy = buy;
    }
    
    public void outputStockPrice() {
        System.out.printf("%s\t%s\t%s\t%s\n", getTimestamp().toString(),
                            getStockName(), String.valueOf(getBuy()),
                            String.valueOf(getSell()));   // Debug
    }
}
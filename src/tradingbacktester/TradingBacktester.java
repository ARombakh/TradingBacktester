/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tradingbacktester;

import java.time.LocalDateTime;

/**
 *
 * @author artyom
 */
public class TradingBacktester {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws InterruptedException {
        StockPrice appleStock = new StockPrice("APPL", LocalDateTime.now(),
                                        10.0, 20.0);
        
        String timestamp = "2025-12-13T19:21:36.698734478";
        
        LocalDateTime timestamp2 = LocalDateTime.parse(timestamp);
        
        System.out.printf("%s\n", appleStock.getTimestamp());   // Debug
        System.out.printf("%s\n", timestamp2);   // Debug
        
        appleStock.setTimestamp(timestamp2);
        
        System.out.println("appleStock is ");
        
        appleStock.outputStockPrice();
        
        System.out.printf("%s\n", appleStock.getTimestamp());   // Debug
        
        StockPriceHistory apple = new StockPriceHistory("APPL");
                
        apple.addStockPrice(appleStock);
        
        StockPrice newStockPrice = apple.getStockPriceByIx(0);
        
        newStockPrice.outputStockPrice();
                
        Thread.sleep(3000);

        StockPrice applStock2 = new StockPrice("APPL", LocalDateTime.now(),
                                                15.0, 25.0);        
        
        
        apple.addStockPrice(applStock2);
        
        apple.getStockPriceByIx(0).outputStockPrice();
        apple.getStockPriceByIx(1).outputStockPrice();
        
        
        
        System.out.printf("%s %s %s %s\n", newStockPrice.getStockName(),
                                            newStockPrice.getTimestamp(),
                                            String.valueOf(newStockPrice.getBuy()),
                                            String.valueOf(newStockPrice.getSell()));   // Debug
    }
    
}

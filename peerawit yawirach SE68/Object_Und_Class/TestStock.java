package Object_Und_Class;

public class TestStock {
    
    public static void main(String[] args) {

        // Create Stock object
        The_Stock stock = new The_Stock("ORCL", "Oracle Corporation");

        // Set prices
        stock.previousClosingPrice = 34.5;
        stock.currentPrice = 34.35;

        // Display percentage change
        System.out.println("Previous Closing Price: " + stock.previousClosingPrice);
        System.out.println("Current Price: " + stock.currentPrice);
        System.out.printf("Price-change percentage: %.2f%%%n",stock.getChangePercent());
    }
}

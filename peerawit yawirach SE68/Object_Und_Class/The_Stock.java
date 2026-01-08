package Object_Und_Class;

public class The_Stock {
    String symbol,name;
    double previousClosingPrice,currentPrice;

    public The_Stock(String sym, String nam){
        symbol = sym;
        name = nam;
    }

    public double getChangePercent(){
        return ((currentPrice - previousClosingPrice) / previousClosingPrice) * 100;
    }

    public double previousClosingPrice(){
        return previousClosingPrice;
    }

    public double currentPrice(){
        return currentPrice;
    }
}

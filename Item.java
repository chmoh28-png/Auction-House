public class Item {
    double startingPrice;
    double sellingValue;
    int aiStrength;
    String name;

    /**
     * Constructor defining each item user and AI bids on. Each item has a price bidding will start at,
     * a market price it will sell for, an increment used to determine how wanted the item is, and a name.
     * @param price     Initial listed price of the item
     * @param value     How much the item sells for (used if player wins/AI bid system)
     * @param increment Used in calculating AI 'willingness'
     * @param label     Item name
     */
    public Item(double price, double value, int increment, String label) {
        startingPrice=price;
        sellingValue=value;
        aiStrength=increment;
        name=label;
    }

}
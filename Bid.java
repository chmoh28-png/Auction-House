For example:
/**
 * Contains the bidding strategies used by the auction AI.
 *
 * Each strategy uses the item's market value and current
 * highest bid to determine its willingness to participate.
 *
 * Strategies:
 * - Conservative: Limits bidding to 85% of market value.
 * - Moderate: Limits bidding to 105% of market value.
 * - Aggressive: Limits bidding to 125% of market value.
 */
public class Bid {

    public static int aiBid(Item item) {
        boolean bid1 = conservedAI(item);
        boolean bid2 = moderateAI(item);
        boolean bid3 = aggressiveAI(item);
        
        //random 1/3 chance for each to bid.
        int rand = (int) (Math.random() * 3) + 1;
            switch (rand) {
                case 1:
                    if (bid1) {
                        return 1;
                    }
                    break;
                case 2:
                    if (bid2) {
                        return 2;
                    }
                    break;
                case 3:
                    if (bid3) {
                        return 3;
                    }
                    break;
            }
            return 0;
    }

    public static boolean conservedAI(Item item) {
        double maxValue = item.sellingValue * 0.85;
        double currentBid = AuctionHouse.highestBid;

        if (currentBid >= maxValue) {
            return false;
        }

        double willingness = (maxValue - currentBid) / maxValue;

        return Math.random() < willingness;
    }

    public static boolean moderateAI(Item item) {
        double maxValue = item.sellingValue * 1.05;
        double currentBid = AuctionHouse.highestBid;

        if (currentBid >= maxValue) {
            return false;
        }

        double willingness = (maxValue - currentBid) / maxValue;

        return Math.random() < (0.65 + willingness * 0.35);
    }

    public static boolean aggressiveAI(Item item) {
        double maxValue = item.sellingValue * 1.25;
        double currentBid = AuctionHouse.highestBid;

        if (currentBid >= maxValue) {
            return false;
        }

        double willingness = (maxValue - currentBid) / maxValue;

        return Math.random() < (0.85 + willingness * 0.15);
    }
}

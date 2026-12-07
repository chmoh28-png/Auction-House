import java.util.Scanner;
import java.util.ArrayList;
import java.lang.Math;

/**
 * Main controller for the Auction House simulation.
 *
 * Manages the auction process, including item selection,
 * player bidding, AI participation, and market progression.
 *
 * Three AI bidding strategies compete against the player:
 * Conservative, Moderate, and Aggressive.
 *
 * The player begins with a balance of $500 and earns or
 * loses money based on the outcome of each auction.
 *
 * @author Christopher Mohr
 */
public class AuctionHouse {
    static Scanner input = new Scanner(System.in);

    static boolean hasHighestBid;
    static boolean isFirstBid = true;
    static boolean bidLastRound;
    static boolean canBid;

    static int amtOfBidders = 0;
    
    static double balance = 500;
    static double highestBid;
    static double nextBid;
    static double lastAIBid;
    static double difference;
    static double bid;
    static double lastPlayerBid;
    static double timesZeroBidders = 0;

    //================================
    static ArrayList<Item> items = new ArrayList<>();
    //================================
    static Item watch = new Item(12.25, 460, 6, "Aluminum Timepeice");
    static Item necklace = new Item(50, 250, 5, "16K Golden Necklace");
    static Item belt = new Item(35, 1500, 9, "Gilded Leather Belt");
    static Item lantern = new Item (30, 75, 3, "Antique Lantern");
    static {
        items.add(watch);
        items.add(necklace);
        items.add(belt);
        items.add(lantern);
    }


    //================================
    static Item item = watch;
    static Item nextItem = necklace;
    //================================

    static int itemCounter = 0;
    
    public static void main(String[] args) {
        highestBid = item.startingPrice;
        boolean itemIsSold = false;
        difference = highestBid-lastAIBid;
        while (!itemIsSold) {
            bidLastRound = false;
            calculateNextBid(highestBid);
            System.out.println("=========================================");
            System.out.println("        CURRENT ITEM: "+item.name);
            System.out.println("\nYour bank:    $"+balance+"\n");
            System.out.println("Highest bid: $"+highestBid);
            System.out.println("Starting bid: $"+item.startingPrice);
            System.out.println("Your bid: $"+Math.round(lastPlayerBid * 100.0) / 100.0);
            System.out.println("Next Item: "+nextItem.name+", $"+nextItem.startingPrice);
            System.out.println("\nNext Bid: $"+nextBid);

            if (balance >= nextBid) {
                System.out.println("Bid? (Press Enter or input 0 to skip) ");
                String userInput = input.nextLine();

                if (userInput.strip().equals("")) {
                    bid = highestBid*1.3;
                    highestBid = bid;
                    lastPlayerBid = bid;
                    hasHighestBid = true;
                    bidLastRound = true;
                    timesZeroBidders = 0;
                } else if (userInput.equals("0")) {
                    System.out.println("No bid");
                    bidLastRound = false;
                } else {
                    System.out.println("Invalid input. Skipping your turn");
                }
            } else {
                System.out.println("You do not have enough money to continue bidding.");
            }

            highestBid = Math.round(highestBid * 100.0) / 100.0;

            System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");

            roughlyTwoBidders();
            isFirstBid = false;
        }
    
    }

    public static void roughlyTwoBidders() {
        //random bid amt, random # of bidders
        //===================================
        int bid = 0;
        amtOfBidders = 0;

        ArrayList<Integer> previousBidders = new ArrayList<>();

        int rand = (int) (Math.random() * 3) + 1;
        for (int i = 0; i <= rand; i++) {
            bid = Bid.aiBid(item);
            if (bid > 0) {
                calculateNextBid(highestBid);
            }
            switch (bid) {
                case 1: // conserved AI is chosen to bid
                    if (!previousBidders.contains(1)) {
                        System.out.println("'Conserved' bid $"+nextBid+"!");
                        highestBid = nextBid;
                        amtOfBidders++;
                        hasHighestBid = false;
                        previousBidders.add(bid);
                    }
                    break;
                case 2: // moderate AI is chosen to bid
                    if (!previousBidders.contains(2)) {
                        System.out.println("'Moderate' bid $"+nextBid+"!");
                        highestBid = nextBid;
                        amtOfBidders++;
                        hasHighestBid = false;
                        previousBidders.add(bid);
                    }
                    break;
                case 3: // aggressive AI is chosen to bid
                    if (!previousBidders.contains(3)) {
                        System.out.println("'Aggressive' bid $"+nextBid+"!");
                        highestBid = nextBid;
                        amtOfBidders++;
                        hasHighestBid = false;
                        previousBidders.add(bid);
                    }
                    break;
            }
            

        }
        if (amtOfBidders == 0 && !bidLastRound) {
            timesZeroBidders++;
            if (timesZeroBidders == 1) {
                System.out.println("Going once...       (no bidders)");
            } else if (timesZeroBidders == 2) {
                System.out.println("Going twice...");
            } else if (timesZeroBidders == 3) {
                if (hasHighestBid) {
                    System.out.println("You bought this item for $"+highestBid+"! It's value was $"+item.sellingValue+".");
                    balance += item.sellingValue;
                    balance -= highestBid;
                    market();
                } else {
                    System.out.println("Another bidder bought this item for $"+highestBid+".");
                    market();
                }
            }
        } else {
            timesZeroBidders = 0;
        }
    }

    public static void calculateNextBid(double topBid) {
        double v = item.sellingValue;
        double i = item.aiStrength;

        double p2 = v*(i/1000)*(1+Math.pow((topBid/v), 1.5));
        nextBid = Math.round((topBid + Math.max(0.5, p2)) * 100) / 100;
    }

    public static void market() {
        
        System.out.println("Play again? (press Enter)");
        String userInput = input.nextLine();

        if (!(userInput.equals(""))) {
            System.exit(0);
        }
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");


        itemCounter++;
        if (itemCounter >= items.size()) {
            itemCounter = 0;
        }

        lastPlayerBid = 0;
        
        // logic to move on to the next item
        item = items.get(itemCounter);
        nextItem = items.get((itemCounter + 1) % items.size());
        highestBid = item.startingPrice;
        bid = 0;
        hasHighestBid = false;
        bidLastRound = false;
        timesZeroBidders = 0;
    }
}

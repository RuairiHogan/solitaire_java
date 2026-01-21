package PatienceGame;

public class Utility {
    public static boolean check4Ints(String line){
        // Check if it can change the string to intgers
        try{
            Integer.parseInt(line);
            return true;
        }
        // Catch the error when changing to integers
        catch (NumberFormatException e) {
            return false;
        }        
    }
    
    public static String determineColor(String suit) {
        if (suit.equals("H") || suit.equals("D")) {
            return "Red";
        } else if (suit.equals("C") || suit.equals("S")) {
            return "Black";
        }
        return null; // In case of an invalid suit
    }

    public static int getCardValue(String cardNumber){
        switch (cardNumber) {
            case "A": // Ace
                return 1; // Assign a value of 1 to Ace
            case "J": // Jack
                return 11; // Assign a value of 11 to Jack
            case "Q": // Queen
                return 12; // Assign a value of 12 to Queen
            case "K": // King
                return 13; // Assign a value of 13 to King
            default: // Numeric cards
                return Integer.parseInt(cardNumber); // Convert the numeric rank to an integer
        }

    }
    public static boolean checkLegal(String sourceCard, String destinationCard){
        String destinationSuite = destinationCard.substring(destinationCard.length() - 1); // Get the last character (suit)
        String sourceSuite = sourceCard.substring(sourceCard.length() - 1); // Get the last character (suit)
        
        String destinationRank = destinationCard.substring(0, destinationCard.length() - 1); // Get everything except the last character (rank)
        String sourceRank = sourceCard.substring(0, sourceCard.length() - 1); // Get everything except the last character (rank)
   
        // Converting the rank of the card to the value
        int sourceNum = Utility.getCardValue(sourceRank); // Getting the actual rank of the card
        int destinationNum = Utility.getCardValue(destinationRank); // Getting the actual rank of the card
        
        if ((Utility.determineColor(sourceSuite) != Utility.determineColor(destinationSuite)) && (destinationNum-sourceNum == 1)){
            return true;
        }
        return false;
    }
}

package PatienceGame;
import java.util.*;

public class Foundation {
    // Initialising variables
    private ArrayList<ArrayList<String>> suitePiles;


    public Foundation(){
        suitePiles = new ArrayList<ArrayList<String>>();

        // Initialize the four piles
        for (int i = 0; i < 4; i++) {
            suitePiles.add(new ArrayList<String>());
        }

    }

    // Function for adding a card to a pile
    public int addCard(String sourceCard, String suite){
        // Getting which pile the suit is in
        int pileNum = suiteValue(suite);
        String destinationCard;
        String sourceSuite = "";
        int sourceNum = 0;

        if (!suitePiles.get(pileNum).isEmpty()) {
            destinationCard = suitePiles.get(pileNum).get(suitePiles.get(pileNum).size()); // Getting the destination card

            String destinationSuite = destinationCard.substring(destinationCard.length() - 1); // Get the last character (suit)
            sourceSuite = sourceCard.substring(sourceCard.length() - 1); // Get the last character (suit)
            
            String destinationRank = destinationCard.substring(0, destinationCard.length() - 1); // Get everything except the last character (rank)
            String sourceRank = sourceCard.substring(0, sourceCard.length() - 1); // Get everything except the last character (rank)
    
            // Converting the rank of the card to the value
            sourceNum = Utility.getCardValue(sourceRank); // Getting the actual rank of the card
            int destinationNum = Utility.getCardValue(destinationRank); // Getting the actual rank of the card


            // Checking if the move is legal, if so move card
            if ((sourceSuite == destinationSuite) && (destinationNum-sourceNum == -1)){
                suitePiles.get(pileNum).add(sourceCard);
                return Patience.LEGAL_MOVE; 
            }

            else {
                return Patience.ILLEGAL_MOVE;
            }
        }
        else{
            // Checking if the move is legal, if so move card
            if ((sourceSuite == suite)&&(sourceNum == 1)){
                suitePiles.get(pileNum).add(sourceCard);

                return Patience.LEGAL_MOVE;
            }
            else {
                return Patience.ILLEGAL_MOVE;
            }

        }

    }

    // Function for removing the last card from a pile
    public String removeLastCard(String suite){
        int pileNum = suiteValue(suite); // Changing the suite to a pile number 
        
        if (!suitePiles.get(pileNum).isEmpty()) {
            return suitePiles.get(pileNum).remove(suitePiles.get(pileNum).size()-1);
        }
        return null; // Return null if deck is empty
    }

    // Function for removing the last card from a pile
    public String getLastCard(String suite){
        int pileNum = suiteValue(suite); // Changing the suite to a pile number 
        
        if (!suitePiles.get(pileNum).isEmpty()) {
            return suitePiles.get(pileNum).get(suitePiles.get(pileNum).size()-1);
        }
        return null; // Return null if deck is empty
    }

    // Function for getting the lane number of each suite
    public static int suiteValue(String suite){
        // switch to change each suite to an integer lane value
        switch(suite.toUpperCase()){
            case "H":
            return 0;
            case "D":
            return 1;            
            case "S":
            return 2;            
            case "C":
            return 3;
            default:
            return Patience.INVALID_INPUT;
    }
}
    public void printFoundation(){
        System.out.println("Hearts : " + suitePiles.get(0));
        System.out.println("Diamonds : " + suitePiles.get(1));
        System.out.println("Spades : " + suitePiles.get(2));
        System.out.println("Clubs : " + suitePiles.get(3));            
    }
}

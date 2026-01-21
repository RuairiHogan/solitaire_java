package PatienceGame;

import java.util.*;


public class Table {
    // Variables
    private ArrayList<ArrayList<String>> hiddenLanes;
    private ArrayList<ArrayList<String>> showingLanes;



    // Methods
    
    public Table() {  
        hiddenLanes = new ArrayList<ArrayList<String>>();
        showingLanes = new ArrayList<ArrayList<String>>();


        // Initialize the lanes
        for (int i = 0; i < 7; i++) {
            hiddenLanes.add(new ArrayList<String>());
        }

        for (int i = 0; i < 7; i++) {
            showingLanes.add(new ArrayList<String>());
        }
    
    }

    // function for adding a card to a pile
    public void addCard(String card, int laneNum, boolean hidden){
        if(hidden){
            hiddenLanes.get(laneNum).add(card);
        }
        else{
            showingLanes.get(laneNum).add(card);
        }
    }

    // Function for removing card from a pile
    public String removeLastCard(int laneNum, boolean hidden){
        if(hidden){
            return hiddenLanes.get(laneNum).remove(hiddenLanes.get(laneNum).size()-1);
        }
        else{
            return showingLanes.get(laneNum).remove(showingLanes.get(laneNum).size()-1);
        }
    }

    // Function for removing card from a pile
    public String getLastCard(int laneNum, boolean hidden){
        if(hidden){
            return hiddenLanes.get(laneNum).get(hiddenLanes.get(laneNum).size()-1);
        }
        else{
            return showingLanes.get(laneNum).get(showingLanes.get(laneNum).size()-1);
        }
    }


    // Move function 
    public int laneMove(String str_lane1, String str_lane2){
        // Changing the strings to ints
        int lane1Index = Integer.parseInt(str_lane1)-1;
        int lane2Index = Integer.parseInt(str_lane2)-1;

        // Defining variables outside the if statement
        ArrayList<String> lane1;
        ArrayList<String> lane2;

        if (!showingLanes.get(lane2Index).isEmpty()) {  // Ensure the list is not empty
            // Getting lane2
            lane2  = showingLanes.get(lane2Index); // Getting the lane
            String lastCard = lane2.get(lane2.size() - 1); // Getting the last card from that lane    

            if (!showingLanes.get(lane1Index).isEmpty()){  // Ensure the list is not empty
                // Getting lane1
                lane1  = showingLanes.get(lane1Index); // Getting the lane

                // Iterating through the showing cards in lane1
                for (int i = 0; i < lane1.size(); i++) {
                    String currentCard = lane1.get(i); // Getting the card

                    // Checking if there's a legal move
                    if (Utility.checkLegal(currentCard, lastCard)) {
                        
                        List<String> cardsToMove = new ArrayList<>(lane1.subList(i, lane1.size()));

                        lane2  = showingLanes.get(lane2Index); // Getting the lane
                        // Add the cards to lane2
                        lane2.addAll(cardsToMove);

                        // Removing cards from lane1
                        for (int j = lane1.size() - 1; j >= i; j--) {
                            lane1.remove(j);
                        }

                        // Checking if the lane1 is empty and has hidden cards
                        if (lane1.isEmpty() && !hiddenLanes.get(lane1Index).isEmpty()){
                            
                            String moveCard = removeLastCard(lane1Index, true); // Remove the last card from the hidden deck in lane 1
                            addCard(moveCard, lane1Index, false);  // Add to the top of the showing deck
                        }
                        return Patience.LEGAL_MOVE;
                    }
                    
                }
            }
            return Patience.ILLEGAL_MOVE;
        }
            
        else {
            lane1  = showingLanes.get(lane1Index); // Getting the lane

            // Iterating through the showing cards in lane1
            for (int i = 0; i < lane1.size(); i++) {
                String currentCard = lane1.get(i); // Getting the card
                String currentRank = currentCard.substring(0, currentCard.length() - 1); // Get everything except the last character (rank)

                // Converting the rank of the card to the value
                int currentNumber = Utility.getCardValue(currentRank); // Getting the actual rank of the card

                // Checking if there's a king in the showing pile
                if (currentNumber == 13){

                    // Makes a list of all the cards to move
                    List<String> cardsToMove = new ArrayList<>(lane1.subList(i, lane1.size()));

                    lane2  = showingLanes.get(lane2Index); // Getting the lane
                    // Add the cards to lane2
                    lane2.addAll(cardsToMove);

                    // Removing cards from lane1
                    for (int j = lane1.size() - 1; j >= i; j--) {
                        lane1.remove(j);
                    }

                    // Checking if the lane1 is empty and has hidden cards
                    if(lane1.isEmpty() && !hiddenLanes.get(lane1Index).isEmpty()){
                        String moveCard = removeLastCard(lane1Index, true); // Remove the last card from the hidden deck in lane 1
                        addCard(moveCard, lane1Index, false);  // Add to the top of the showing deck
                    }

                    return Patience.LEGAL_MOVE;
                }                
            }
            return Patience.ILLEGAL_MOVE;
        }
    }
    


    public void printHidden() {
        for (int i = 0; i < hiddenLanes.size(); i++) {
            System.out.println("Lane " + i + ": " + hiddenLanes.get(i));
        }
    }
    public void printShowing() {
        for (int i = 0; i < showingLanes.size(); i++) {
            System.out.println("Lane " + i + ": " + showingLanes.get(i));
        }
    }

public void printTable(){
    // Find the maximum lane size (counting hidden + showing cards)
    int maxLaneSize = 0;
    for (int i = 0; i < 7; i++) {
        int laneSize = hiddenLanes.get(i).size() + showingLanes.get(i).size();
        if (laneSize > maxLaneSize) {
            maxLaneSize = laneSize;
        }
    }

    // Printing lane numbers
    System.out.print("\t\t");
    for (int lane = 0; lane < 7; lane++) {
        System.out.print("Lane " + (lane + 1) + "\t");
    }
    System.out.println();  // Move to the next line after printing lane numbers
    
    // Iterate through each row up to the maximum number of cards in any lane
    for (int row = 0; row < maxLaneSize; row++) {

        System.out.print("\t\t");

        for (int lane = 0; lane < 7; lane++) {
            ArrayList<String> hidden = hiddenLanes.get(lane);
            ArrayList<String> showing = showingLanes.get(lane);

            int hiddenSize = hidden.size();
            int showingSize = showing.size();

            // Print hidden cards (as |XX|) if we are within the hidden card range
            if (row < hiddenSize) {
                System.out.print("|XX|  \t");
            }
            // Print showing cards if we've passed the hidden cards and still have showing cards
            else if (row - hiddenSize < showingSize) {
                System.out.printf("%-6s","[" + showing.get(row - hiddenSize) + "]  \t");
            }
            // Print empty spaces to align the columns if there are no more cards to print in this lane
            else {
                System.out.print("\t");  // Print a tab for alignment
            }
        }
        // Move to the next line after printing one row for all lanes
        System.out.println();
    }

}
}






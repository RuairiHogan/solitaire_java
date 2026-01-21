package PatienceGame;

import java.util.*;




public class Deck {
    // Variables
    //public ArrayList<String> cardlist;
    private String[] cardList = {"AD","2D","3D","4D","5D","6D","7D","8D","9D","10D","JD","QD","KD","AH","2H","3H","4H","5H","6H","7H","8H","9H","10H","JH","QH","KH","AS","2S","3S","4S","5S","6S","7S","8S","9S","10S","JS","QS","KS","AC","2C","3C","4C","5C","6C","7C","8C","9C","10C","JC","QC","KC"};
    private List<String> showingCards;

    
    // Convert the array to a list
    private List<String> hiddenCards = new ArrayList<>(Arrays.asList(cardList));


    
    public Deck(){
        // Initialising Showing cards
        showingCards = new ArrayList<>();
        
        // Shuffle the list
        Collections.shuffle(hiddenCards, new Random());

        System.out.println(hiddenCards);
    }

    public String removeShowingCard(){
        if (!showingCards.isEmpty()) {
            return showingCards.removeLast();
        }
        return null; // Return null if deck is empty
    }

    public String getShowingCard(){
        if (!showingCards.isEmpty()) {
            return showingCards.get(showingCards.size()-1);
        }
        return null; // Return null if deck is empty
    }

    public String removeHiddenCard(){
        if (!hiddenCards.isEmpty()) {
            return hiddenCards.removeLast();
        }
        return null; // Return null if deck is empty            
    }

    public void flipCard(){
        String moveCard = removeHiddenCard();
        if(moveCard != null){
            showingCards.add(moveCard);
        }
        else{
            hiddenCards.addAll(showingCards);
            showingCards.clear();
        }
    }

    // Function to print the uncovered and covered pile
    public void printDeck(){
        if (!hiddenCards.isEmpty()){
            System.out.print("|XX|\t");
        }
        else {
            System.out.print("|  |\t");
        }
        
        if (!showingCards.isEmpty()) {
            System.out.println("[" + showingCards.get(showingCards.size()-1) + "]");
        }
        else {
            System.out.println("|  |");
        }

        //System.out.println(showingCards);
        //System.out.println(hiddenCards);
    }
}


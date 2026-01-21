package PatienceGame;

import java.util.*;

public class Patience {

    // Define error code
    public static final int ILLEGAL_MOVE = 400;
    public static final int LEGAL_MOVE = 200;
    public static final int INVALID_INPUT = 100;
    public static void main(String[] args){
        // Initialising Variables
        boolean hidden = true;
        String moveCard;

        // Initialising Objects
        Deck deck = new Deck();
        Table table = new Table();
        Foundation foundation = new Foundation();
        
        int startColumn = 1;
        for (int i = 0; i < 6; i++) {
            for (int j = startColumn; j < 7; j++){
                moveCard = deck.removeHiddenCard();
                table.addCard(moveCard, j, hidden);
            }
            startColumn++;
        }
        table.printHidden();
        hidden = false;

        for (int j = 0; j < 7; j++){
            moveCard = deck.removeHiddenCard();
            table.addCard(moveCard, j, hidden);
        }

        table.printShowing();
        
        
        String userInput = "a";
        while (userInput.toLowerCase() != "q"){
            //printTable();
            foundation.printFoundation();
            deck.printDeck();
            table.printTable();
            
            Scanner in = new Scanner(System.in);
            System.out.print("Enter the code of the move you want to make: ");
            userInput = in.nextLine();
            switch (userInput.toLowerCase()){
                case "q":
                    userInput = "q";
                    in.close();
                    break;

                case "d":
                    deck.flipCard();                
                    break;

                default:
                    boolean allInts = Utility.check4Ints(userInput);

                    if(allInts){
                        String[] lanes = userInput.split("");  // Splits the input into two strings
                        String lane1 = lanes[0]; // Getting the source lane
                        String lane2 = lanes[1]; // Getting the destination lane

                        // Moving the cards from the userInput
                        table.laneMove(lane1, lane2);
            
                    }
                    else{
                        String[] move = userInput.split("");  // Splits the input into two strings
                        String source = move[0]; // Getting the source location
                        String destination = move[1]; // Getting the destination location
                        String sourceCard;
                        
                        // Making a case to get the source card
                        switch (source.toLowerCase()){
                            case "d":
                            case "h":
                            case "s":
                            case "c":
                                // Take a card from the foundation
                                sourceCard = foundation.getLastCard(source);
                            break;
            
                            case "p":
                                // Take card from the uncovered pile
                                sourceCard = deck.getShowingCard();
                            break;
            
                            default:
                                // Take card from a lane
                                int sourceLane = Integer.parseInt(source); // Changing lane number from String to Integer
                                sourceCard = table.getLastCard(sourceLane-1, hidden);
                            break;
                        }

                        switch(destination.toLowerCase()){
                            case "d":
                            case "h":
                            case "s":
                            case "c":
                                // Add the source card to the foundation
                                foundation.addCard(sourceCard, destination);
                            break;
                        
                            default:
                                // Take add card to a lane
                                int destinationLane = Integer.parseInt(destination); // Changing lane number from String to Integer
                                table.addCard(sourceCard, destinationLane-1, hidden);
                            break;
                        }




                    System.out.println("end");


                    break;
                    


            }
                       

        } 

    }       


    
/*public static void printTable(){
    System.out.println("table");
}*/

}
}
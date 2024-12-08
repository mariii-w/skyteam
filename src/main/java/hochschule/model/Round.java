package hochschule.model;

import java.util.Scanner;

public class Round {
    private int turnsLeft;
    private Pilot pilot;
    private CoPilot coPilot;
    private int currentPlayerIndex;
    private Airplane airplane;
    private Game game;

    public Round(Pilot pilot, CoPilot coPilot, Airplane airplane, Game game){
        turnsLeft = 4;
        this.pilot = pilot;
        this.coPilot = coPilot;
        currentPlayerIndex = 0;
        this.airplane = airplane;
        this.game = game;
    }

    public void playRound(){
        
        while(turnsLeft > 0){
            playTurn();
            if (currentPlayerIndex == 1) {
                turnsLeft--;  
            }
            switchPlayer();
        }
    }

    public void playTurn(){
        Scanner scanner = new Scanner(System.in);
        //Pilots turn
        if(currentPlayerIndex == 0){ 
        System.out.println("It's Pilot's turn.");
        pilot.displayUnassignedDice();
        
        boolean tokenUsed = false;

        if (pilot.hasRerollToken()) {
            System.out.println("You have a reroll token. Do you want to use it? (yes/no)");
            String pilotReroll = scanner.next().toLowerCase();

            if (pilotReroll.equals("yes")) {
                pilot.useRerollToken();
                pilot.displayUnassignedDice();
                tokenUsed = true;
            } else{
                System.out.println("Pilot decided not to use the reroll token.");
            }

            System.out.println("CoPilot, do you want to reroll too? (yes/no)");
            String coPilotReroll = scanner.next().toLowerCase();

            if (coPilotReroll.equals("yes") ) {
                coPilot.useRerollToken();
                pilot.displayUnassignedDice();
                tokenUsed = true;

            } else {
                System.out.println("CoPilot decided not to use the reroll token.");
            }
            
            if(tokenUsed){
                airplane.getAltitude().getRerollToken().setQuantity(airplane.getAltitude().getRerollToken().getQuantity() - 1);
                System.out.println("Reroll token count reduced. Remaining tokens: " + airplane.getAltitude().getRerollToken().getQuantity());
            }
      
        handleCoffeeToken(pilot, scanner);

        pilot.displayUnassignedDice();

        int diceIndex = -1;
           do {
               System.out.println("Choose a dice from range 1-" + pilot.getUnassignedDice().size());
               diceIndex = scanner.nextInt()-1; //subtracts it by one for index
           } while (diceIndex < 0 || diceIndex >= pilot.getUnassignedDice().size() ); 

           int selectedDiceValue = pilot.getUnassignedDice().get(diceIndex).getDiceValue();
           System.out.println("You selected dice value: " + selectedDiceValue);

           System.out.println("Where do you want to place your dice?");
           System.out.println("Available options: engine, axis, radio, landing gears, brake, coffee");

           String playerInput = scanner.next().toLowerCase();
           System.out.println("Select Placeholder");
           int placeHolder = scanner.nextInt();

           pilot.placeDice(selectedDiceValue, playerInput, placeHolder);

           pilot.getUnassignedDice().get(diceIndex).assign();

           if(airplane.getAxis().getPilotAxisField().isFilled() && airplane.getAxis().getCoPilotAxisField().isFilled()){  //in case axis reaches x prematurely, end game
                if(airplane.getAxis().getCurrentTilt() == 6 || airplane.getAxis().getCurrentTilt() == 1){
                        checkRoundConditions();
                        game.endGame();
                        return;
                }
            }
       }
        //CoPilots turn
       else {
           System.out.println("It's CoPilot's turn.");
           System.out.println("These are your unassigned dice: ");
           coPilot.displayUnassignedDice();


           handleCoffeeToken(pilot, scanner);

           coPilot.displayUnassignedDice();

           int diceIndex=-1;
           do {
               System.out.println("Choose a dice from range 1-" + coPilot.getUnassignedDice().size());
               diceIndex = scanner.nextInt() - 1; //once again so its zero based
           } while (diceIndex < 0 || diceIndex >= coPilot.getUnassignedDice().size() );

           int selectedDiceValue = coPilot.getUnassignedDice().get(diceIndex).getDiceValue();
           System.out.println("You selected dice value: " + selectedDiceValue);

           System.out.println("Where do you want to place your dice?");
           System.out.println("Available options: engine, axis, radio, flaps, coffee");

           String playerInput = scanner.next().toLowerCase();
           System.out.println("Select Placeholder");
           int placeHolder = scanner.nextInt();

           coPilot.placeDice(selectedDiceValue, playerInput, placeHolder);

           coPilot.getUnassignedDice().get(diceIndex).assign();

           if(airplane.getAxis().getPilotAxisField().isFilled() && airplane.getAxis().getCoPilotAxisField().isFilled()){  //in case axis reaches x prematurely, end game
            if(airplane.getAxis().getCurrentTilt() == 6 || airplane.getAxis().getCurrentTilt() == 1){
                    checkRoundConditions();
                    game.endGame();
                    return;
                    }
                }

            }
        }
    }

    public void switchPlayer(){
        currentPlayerIndex = (currentPlayerIndex == 0) ? 1 : 0;  //0 for pilot, 1 for copilot
        System.out.println("Next player is: " + (currentPlayerIndex == 0 ? "Pilot" : "CoPilot"));
    }

    public boolean checkRoundConditions(){

        if(!pilot.hasDicesOnRequiredFields() && !pilot.hasDicesOnRequiredFields())
            return false;
        if(!airplane.checkAirplaneConditions())
            return false;
        else
            return true;
    }


    public void handleCoffeeToken(Player player, Scanner scanner) {
        if (player.getCoffeeToken().getQuantity() >= 1) {
            System.out.println("You have a Coffee Token. Do you want to use it? (yes/no)");
            String useCoffeeToken = scanner.next().toLowerCase();
            
            if (useCoffeeToken.equals("yes")) {
                System.out.println("Choose a dice from range 1-" + player.getUnassignedDice().size());
                int diceIndex;
                do {
                    diceIndex = scanner.nextInt() - 1; // adjust to 0-based index
                } while (diceIndex < 0 || diceIndex >= player.getUnassignedDice().size());
    
                player.getCoffeeToken().useCoffeeToken(player.getUnassignedDice().get(diceIndex), airplane);
                System.out.println("Coffee Token used.");
            } else {
                System.out.println("You decided not to use the Coffee Token.");
            }
        }
    }
}

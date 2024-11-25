package model;
public class Round {
    private int turnsLeft;
    private Pilot pilot;
    private coPilot coPilot;
    private int currentPlayerIndex;
    private Airplane airplane;

    public Round(Player pilot, Player coPilot, Airplane airplane){
        turnsLeft=4;
        this.pilot=pilot;
        this.coPilot=coPilot;
        currentPlayerIndex=0;
        this.airplane=airplane;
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
       if(currentPlayerIndex == 0){
        System.out.println("It's Pilot's turn.");
        // pilot takes action, will be added
       }
        else{
            System.out.println("It's CoPilot's turn.");
            //copilot takes action, will be added
        }
       }

    public void switchPlayer(){
        currentPlayerIndex = (currentPlayerIndex == 0) ? 1 : 0;  //0 for pilot, 1 for copilot
        System.out.println("Next player is: " + (currentPlayerIndex == 0 ? "Pilot" : "CoPilot"));

    }

    public void checkRoundConditions(){

        // logic to check if you can progress to next round

        game.nextRound(); //still not sure about this
        
    }
}

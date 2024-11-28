package model;

import java.util.Scanner;

public class Round {
    private int turnsLeft;
    private Pilot pilot;
    private CoPilot coPilot;
    private int currentPlayerIndex;
    private Airplane airplane;

    public Round(Pilot pilot, CoPilot coPilot, Airplane airplane){
        turnsLeft = 4;
        this.pilot = pilot;
        this.coPilot = coPilot;
        currentPlayerIndex = 0;
        this.airplane = airplane;
    }

    public void playRound(){
        coPilot.rerollDice();
        pilot.rerollDice();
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
       if(currentPlayerIndex == 0){
           System.out.println("It's Pilot's turn.");
           int dice;
           do {
               System.out.println("Choose a dice from range 1-4");
               dice = scanner.nextInt() + 1;
           } while (dice < 1 || dice > 4);

           System.out.println("Choose Placeholder : ");
           String placeHolder = scanner.next();

           pilot.placeDice(pilot.dices.get(dice).getDiceValue(), placeHolder);
       }
       else {
           System.out.println("It's CoPilot's turn.");
           int dice;
           do {
               System.out.println("Choose a dice from range 1-4");
               dice = scanner.nextInt() + 1;
           } while (dice < 1 || dice > 4);

           System.out.println("Choose Placeholder : ");
           String placeHolder = scanner.next();

           coPilot.placeDice(coPilot.dices.get(dice).getDiceValue(), placeHolder);
        }
       }

    public void switchPlayer(){
        currentPlayerIndex = (currentPlayerIndex == 0) ? 1 : 0;  //0 for pilot, 1 for copilot
        System.out.println("Next player is: " + (currentPlayerIndex == 0 ? "Pilot" : "CoPilot"));
    }

    public boolean checkRoundConditions(){
        // Check for the conditions for that specific round using boolean outputs.
        if(!airplane.checkAirplaneConditions()) return false;
        return true;
    }
}

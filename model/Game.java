package model;
import java.util.Scanner;

public class Game{
    private boolean gameOver;
    private Pilot pilot;
    private Airplane airplane;
    private CoPilot coPilot;
    private Round currentRound;
    private int currentRoundNumber;

    public Game() {
        airplane = new Airplane();
        currentRoundNumber = 1;
        startGame();
    }

    public void startGame(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome To The Game");


        System.out.println("Enter your name Player 1: ");
        String name1 = scanner.nextLine();

        System.out.println("Enter your name Player 2: ");
        String name2 = scanner.nextLine();

        System.out.println("Enter role for " + name1 + " : (1 for Pilot, 2 for CoPilot)");
        int roleChoice1 = scanner.nextInt();

        scanner.nextLine(); //goes to next line
            
        if(roleChoice1 == 1){
            pilot = new Pilot(name1, airplane);
            coPilot = new CoPilot(name2, airplane);
        }
        else{
            pilot = new Pilot(name2, this.airplane);
            coPilot = new CoPilot(name1, this.airplane);
        }

        startRound();
    }

    public void startRound(){
        currentRound = new Round(pilot, coPilot, airplane);
        System.out.println("ROUND : " + currentRoundNumber);

        Scanner scanner = new Scanner(System.in);
        String input;

        do {
            System.out.println("Press Y to roll the dices :");
            input = scanner.nextLine();
        } while (!input.equalsIgnoreCase("y")); // Repeat until 'y' or 'Y' is entered

        currentRound.playRound();

        nextRound();
    }

    public void nextRound(){
        boolean stillAlive = currentRound.checkRoundConditions();

        if(stillAlive && currentRoundNumber < 7){
        currentRoundNumber++;
        airplane.getAltitude().adjustAltitude(currentRoundNumber);
        startRound();
        }
        else{
            endGame();
        }
    }

    public void endGame(){
        if(checkWinningConditions(this)){
            System.err.println("You won!");
        }
        else{
            System.err.println("You lost! :(");
        }
    }

    public boolean checkWinningConditions(Game game){

        if(airplane.getEngine().getDistanceToAirport() !=0 ){
            return false;
        }

        if(airplane.getAxis().getCurrentTilt() != 0){
            return false;
        }

        for(boolean gear: airplane.getLandingGears().getLandingGearStatus()){
            if(!gear){
                return false;
            }
        }

        for(boolean flap: airplane.getFlaps().getFlapsStatus()){
            if(!flap){
                return false;
            }
        }

        int airplaneSpeed = airplane.getEngine().getSpeed();
        if (airplaneSpeed > airplane.getBrakes().getRedMarker()){
            return false;
        }

        return true;
    }
}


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
    }

    public void startGame(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome To The Game");


            System.out.println("Enter your name Player 1: ");
            String name1= scanner.nextLine();

            System.out.println("Enter your name Player 2: ");
            String name2= scanner.nextLine();

            System.out.println("Enter role for "+ name1 + " : (1 for Pilot, 2 for CoPilot)");
            int roleChoice1 = scanner.nextInt();

            scanner.nextLine(); //goes to next line
            
            if(roleChoice1==1){
                pilot=new Pilot(name1, airplane);
                coPilot=new CoPilot(name2, airplane);
            }
            else{
                pilot=new Pilot(name2, airplane);
                coPilot=new CoPilot(name1, airplane);
            }
            startRound();
    }

    public void startRound(){
        currentRound=new Round(players[0], players[1], airplane);
        currentRoundNumber=1;
        
        currentRound.playRound();
    }

    public void nextRound(){

        if(currentRoundNumber<8){
        currentRoundNumber++;
        airplane.getAltitude().adjustAltitude(currentRoundNumber);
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
        for(boolean gear: pilot.getLandingGear().getLandingGearStatus()){
            if(!gear){
                return false;
            }
        }
        for(boolean flap: airplane.getFlaps().getFlapsStatus()){
            if(!flap){
                return false;
            }
        }

        int engineSum=pilot.getDices().get(0).getDiceValue() + coPilot.getDices().get(0).getDiceValue(); //i assumed the first dice of both players is assigned to the engine field, i will change this in the future

        if(engineSum < airplane.getBrakes().getRedMarker()){
            return false;
        }

        return true;
    }
}


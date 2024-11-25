package model;
import java.util.Scanner;

public class Game{
    private boolean gameOver;
    private Player[] players;
    private Round currentRound;
    private int currentRoundNumber;



    public Game(){
        players=new Player[2];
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
                players[0]=new Pilot(name1);
                players[1]=new CoPilot(name2);
            }
            else{
                players[0]=new CoPilot(name1);
                players[1]=new Pilot(name2);
            }
            startRound();
    }

    public void startRound(){
        currentRound=new Round(players[0], players[1], this);
        currentRoundNumber=1;
        
        currentRound.playRound();
    }

    public void nextRound(){

        if(currentRoundNumber<8){
        currentRoundNumber++;
        Airplane airplane = players[0].getAirplane().getAltitude().adjustAltitude(currentRoundNumber);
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
        Pilot pilot=(Pilot) game.players[0];
        CoPilot coPilot = (CoPilot) game.players[1];
        Airplane airplane = pilot.getAirplane();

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
        for(boolean flap: coPilot.getFlaps().getFlapsStatus()){
            if(!flap){
                return false;
            }
        }

        int engineSum=pilot.getDices()[0].getValue() + coPilot.getDices()[0].getValue(); //i assumed the first dice of both players is assigned to the engine field, i will change this in the future

        if(engineSum < pilot.getBrakes().getRedMarker()){
            return false;
        }

        return true;
    }
}


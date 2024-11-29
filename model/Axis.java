package model;
public class Axis {
    private int currentTilt;
    private int pilotDice;
    private int coPilotDice;

    public Axis(){
        currentTilt = 3;
        pilotDice = 0;           
        coPilotDice = 0; 
    }

    public void adjustTilt(int pilotDice, int coPilotDice){
        
        int difference = pilotDice - coPilotDice;
        currentTilt += difference; 

        if (currentTilt < 1 || currentTilt > 5) {

            System.out.println("The plane has spun and crashed!");
            currentTilt = -1;

        } else {
            System.out.println("Axis adjusted. Current tilt: " + currentTilt);
        }
    }

    public void placePilotDice(int diceValue) {
        this.pilotDice = diceValue;
    }

    public void placeCoPilotDice(int diceValue) {
        this.coPilotDice = diceValue;
    }

    public int getPilotDice() {
        return pilotDice;
    }

    public int getCoPilotDice() {
        return coPilotDice;
    }

    public int getCurrentTilt(){
        return currentTilt;
    }


}

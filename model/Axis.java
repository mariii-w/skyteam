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
        if(pilotDice > coPilotDice){
            currentTilt --;
        } else if (pilotDice < coPilotDice) {
            currentTilt ++;
        }

        if (currentTilt < 1 || currentTilt > 5) {
            currentTilt = -1;
            // If ever -1 it means plane was tilted 90 degrees and you loose the game.
            // Always check for current tilt value after calling adjustTilt method.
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

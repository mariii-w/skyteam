package model;
public class Axis {
    private int currentTilt;

    public Axis(){
        currentTilt = 3;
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

    public int getCurrentTilt(){
        return currentTilt;
    }

}

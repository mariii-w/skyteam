package hochschule.model;
public class Axis {
    private int currentTilt;
    private int pilotDice;
    private int coPilotDice;

    public Axis(){
        currentTilt = 3;
        pilotDice = 0;           
        coPilotDice = 0; 
    }

    public void adjustTilt(){

        if(pilotDice > coPilotDice){
            currentTilt --;
        } else if (pilotDice < coPilotDice) {
            currentTilt ++;
        }

        if (currentTilt < 1 || currentTilt > 5) {
            currentTilt = -1;
            System.out.println("Plane tilted 90 degrees. GAME OVER");
        } else {
            System.out.println("Axis adjusted. Current tilt: " + currentTilt);
        }
    }

    public void placePilotDice(int diceValue) {
        if (diceValue > 0 && diceValue < 7) {
            this.pilotDice = diceValue;
        } else {
            throw new IllegalArgumentException("Not a valid dice input");
        }
    }

    public void placeCoPilotDice(int diceValue) {
        if (diceValue > 0 && diceValue < 7) {
            this.coPilotDice = diceValue;
        } else {
            throw new IllegalArgumentException("Not a valid dice input");
        }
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

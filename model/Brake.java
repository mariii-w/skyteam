package model;
public class Brake {
    private int redMarker;
    private boolean [] brakeStatus;

    public Brake(){
        redMarker = 2;
        brakeStatus = new boolean[3];
    }

    public void deployBrakes(int pilotInput){
        if (!brakeStatus[0] && pilotInput == 2) {
            brakeStatus[0] = true;
            redMarker = pilotInput;
        } else if (brakeStatus[0] && !brakeStatus[1] && pilotInput == 4) {
            brakeStatus[1] = true;
            redMarker = pilotInput;
        } else if (brakeStatus[1] && !brakeStatus[2] && pilotInput == 6) {
            brakeStatus[2] = true;
            redMarker = pilotInput;
        }
    }
    public void brakeLastRound(){

    }
    
    public void setRedMarker(int redMarker){
        this.redMarker=redMarker;
    }

    public int getRedMarker(){
        return redMarker;
    }
}

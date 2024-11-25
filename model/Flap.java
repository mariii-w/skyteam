package model;
public class Flap{
    private boolean[] flapsStatus;

    public Flap(){
        flapsStatus = new boolean[4];
    }

    public void deployFlaps(int coPilotInput, Airplane airplane){
        if(!flapsStatus[0] && (coPilotInput == 1 || coPilotInput == 2)) {
            flapsStatus[0] = true;
            airplane.getEngine().shiftOrangeMarker();
        }
        if(flapsStatus[0] && !flapsStatus[1] && (coPilotInput == 2 || coPilotInput == 3)) {
            flapsStatus[1] = true;
            airplane.getEngine().shiftOrangeMarker();
        }
        if(flapsStatus[1] && !flapsStatus[2] && (coPilotInput == 4 || coPilotInput == 5)) {
            flapsStatus[2] = true;
            airplane.getEngine().shiftOrangeMarker();
        }
        if(flapsStatus[2] && !flapsStatus[3] && (coPilotInput == 5 || coPilotInput == 6)) {
            flapsStatus[3] = true;
            airplane.getEngine().shiftOrangeMarker();
        }
    }
    public void updateOrangeMarker(){

    }

    public boolean[] getFlapsStatus(){
        return flapsStatus;
    }

    public void setFlapsStatus(boolean[] flapsStatus){
        this.flapsStatus=flapsStatus;
    }
}
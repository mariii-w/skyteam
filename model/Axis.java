package model;
public class Axis {
    private int currentTilt;

    public Axis(){
        currentTilt = 0;
    }

    public void adjustTilt(){

    }

    public int getCurrentTilt(){
        return currentTilt;
    }
    
    public void setCurrentTilt(int tilt){
        this.currentTilt=tilt;
    }
}

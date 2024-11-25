package model;
public class Engine {
    private int currentPosition;
    private int distanceToAirport;
    private int speed;
    private int blueMarker;
    private int orangeMarker;

    public Engine(){
        currentPosition = 0;
        distanceToAirport = 7;
        speed = 0;
        blueMarker = 5;
        orangeMarker = 9;
    }

    public void shiftBlueMarker(){
        blueMarker ++;
    }

    public void shiftOrangeMarker(){
        orangeMarker ++;
    }

    public void adjustSpeed(){
        // Total of 2 dice values when dices are placed in engine placeholders.
    }

    public void adjustPosition(){
        // Retraction of track according to total speed and position of markers.
    }

    public int getCurrentPosition(){
        return currentPosition;
    }

    public int getDistanceToAirport(){
        return distanceToAirport;
    }

    public void setBlueMarker(int blueMarker){
        this.blueMarker=blueMarker;
    }
    
    public void setOrangeMarker(int orangeMarker){
        this.orangeMarker=orangeMarker;
    }
}

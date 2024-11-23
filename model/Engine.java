package model;
public class Engine {
    private int currentPosition;
    private int distanceToAirport;
    private int speed;
    private int blueMarker;
    private int orangeMarker;

    public Engine(){
        currentPosition=0;
        distanceToAirport=7;
        speed=0;
        blueMarker=5;
        orangeMarker=9;
    }
    public void adjustSpeed(){

    }
    public void adjustPosition(){

    }
    public int getCurrentPosition(){
        return currentPosition;
    }
    public int getDistanceToAirport(){
        return distanceToAirport;
    }
}

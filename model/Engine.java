package model;

import java.util.ArrayList;

public class Engine {
    private int currentPosition;
    private int distanceToAirport;
    private int speed;
    private int blueMarker;
    private int orangeMarker;

    private int pilotDice;
    private int coPilotDice;

    public Engine(){
        currentPosition = 0;
        distanceToAirport = 6;
        speed = 0;
        blueMarker = 5;
        orangeMarker = 9;
        pilotDice = 0;  
        coPilotDice = 0;
    }


    public void placePilotDice(int diceValue) {
        this.pilotDice = diceValue;  
    }

    public void placeCoPilotDice(int diceValue) {
        this.coPilotDice = diceValue; 
    }

    public void shiftBlueMarker(){
        blueMarker++;
    }

    public void shiftOrangeMarker(){
        orangeMarker++;
    }
    public void adjustSpeed(ArrayList<Integer> planeOnTrack, Airplane airplane){
        speed = 0;
        speed = pilotDice+coPilotDice;
        System.out.println("Speed adjusted to: " +  speed);
        updatePosition(planeOnTrack);
    }

    public boolean updatePosition(ArrayList<Integer> planesOnTrack){
        if (speed < blueMarker) {
        System.out.println("Plane does not move.");
        return true;
    } else if (speed >= blueMarker && speed <= orangeMarker) {
        // Move 1 step
        if (checkPlanesOnTrack(planesOnTrack, currentPosition + 1)) {
            currentPosition++;
            System.out.println("Plane moves 1 step. Current position: " + currentPosition);
            return true;
        } else {
            System.out.println("There were planes on your track. You crashed.");
            return false;
        } 

    } else if (speed > orangeMarker) {
        // Move 2 steps
        if (checkPlanesOnTrack(planesOnTrack, currentPosition + 1) &&
            checkPlanesOnTrack(planesOnTrack, currentPosition + 2)) {
            currentPosition += 2;
            System.out.println("Plane moves 2 steps. Current position: " + currentPosition);
            return true;
        } else {
            System.out.println("There were planes on your track. You crashed.");
            return false;
        }
    }
    return false;
    }

    public boolean checkWinLossConditionForEngine(Airplane airplane, ArrayList<Integer> planesOnTrack){
        int altitude = airplane.getAltitude().getAltitudeValue();
         if (altitude == 0 && currentPosition < distanceToAirport) {
            System.out.println("You crash-landed before reaching the airport!");
            return false;
        }

        if (currentPosition == distanceToAirport && speed >= blueMarker) {
            System.out.println("You lost! You overshoot the airport.");
            return false;  
        }
        if(!updatePosition(planesOnTrack)) return false;
        return true;
    }
/*
    public void adjustSpeed(ArrayList<Integer> planesOnTrack, Airplane airplane){

        speed = 0;
        speed = pilotDice + coPilotDice;

        System.out.println("Speed adjusted to: " +  speed);

        adjustPosition(planesOnTrack, airplane.getAltitude().getAltitudeValue());
    }
    


    public void adjustPosition(ArrayList<Integer> planesOnTrack, int altitude){

        if (altitude == 0 && currentPosition < distanceToAirport) {
            System.out.println("You crash-landed before reaching the airport!");
            return;
        }

        if (currentPosition == distanceToAirport && speed >= blueMarker) {
            System.out.println("You lost! You overshoot the airport.");
            return;  
        }
        

        if(speed < blueMarker){
            System.out.println("Plane does not move.");
        }
        else if(speed >= blueMarker && speed <= orangeMarker){
            currentPosition++;
            if (checkPlanesOnTrack(planesOnTrack, currentPosition)) {
                System.out.println("Plane moves 1 step. Current position: " + currentPosition);
            }
            else{
                return;
            }
        }
        else if(speed >= orangeMarker){
            if(checkPlanesOnTrack(planesOnTrack, currentPosition+1) && checkPlanesOnTrack(planesOnTrack, currentPosition+2)){
            currentPosition += 2;
            System.out.println("Plane moves 2 steps. Current position: " + currentPosition);
            }
            else{
                return;
            }
        }

        if (currentPosition > distanceToAirport) { 
            currentPosition = distanceToAirport; 
            System.out.println("You overshoot the plane!");
            return;
        }

        if (currentPosition == distanceToAirport) {
            System.out.println("Plane reached the airport.");
        } 
        
    }
    */
    

    public boolean checkPlanesOnTrack(ArrayList<Integer> planesOnTrack, int currentPosition){
       if(planesOnTrack.get(currentPosition) != 0){
        System.out.println("There were planes on your track. You crashed.");
        return false;
       }
       else{
        return true;
       }
    }

    //getters

    public int getCurrentPosition(){
        return currentPosition;
    }

    public int getDistanceToAirport(){
        return distanceToAirport;
    }

    public int getSpeed() {
        return speed;
    }
    public int getPilotDice(){
        return pilotDice;
    }
    public int getCoPilotDice(){
        return coPilotDice;
    }

    // setters

    public void setBlueMarker(int blueMarker){
        this.blueMarker = blueMarker;
    }
    
    public void setOrangeMarker(int orangeMarker){
        this.orangeMarker = orangeMarker;
    }


}

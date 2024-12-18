package hochschule.model;

import java.util.ArrayList;
import java.util.Arrays;

public class Engine {
    private int currentPosition;
    private int airportLocation;
    private int speed;
    private int blueMarker;
    private int orangeMarker;
    private boolean result;

    private Field pilotField;
    private Field coPilotField;

    public Engine(){
        currentPosition = 0;
        airportLocation = 6;
        speed = 0;
        blueMarker = 4;
        orangeMarker = 8;
        pilotField = new Field("Pilot Engine Field", Arrays.asList(1,2,3,4,5,6));
        coPilotField = new Field("CoPilot Engine Field", Arrays.asList(1,2,3,4,5,6));
    }


    public void placePilotDice(int diceValue) {
        if (!pilotField.setDiceValue(diceValue)) {
            throw new IllegalArgumentException("Invalid dice value for Pilot Engine Field");
        }  
    }

    public void placeCoPilotDice(int diceValue) {
        if (!coPilotField.setDiceValue(diceValue)) { //calls the function which returns true/false
            throw new IllegalArgumentException("Invalid dice value for Co-Pilot Engine Field");
        } 
    }

    public void shiftBlueMarker(){
        blueMarker++;
    }

    public void shiftOrangeMarker(){
        orangeMarker++;
    }

    public void adjustSpeed(ArrayList<Integer> planeOnTrack){
        speed = pilotField.getPlacedDice() + coPilotField.getPlacedDice();
        System.out.println("Speed adjusted to: " +  speed);
        updatePosition(planeOnTrack);
    }

    // I have changed this method from boolean to void and set the variable result to check
    // if position is updated or not
    // I just access to the result of this method based on variable result
    // and not use the whole method to check for condition to avoid the repeat of this method to affect the calculation of current position for each round
    public void updatePosition(ArrayList<Integer> planesOnTrack){
        if (speed < blueMarker) {
        System.out.println("Plane does not move.");
        result = true;
        return;
        } else if (speed >= blueMarker && speed <= orangeMarker) {
        // Move 1 step
        if (checkPlanesOnTrack(planesOnTrack, currentPosition + 1)) {
            currentPosition++;
            result = true;
            System.out.println("Plane moves 1 step. Current position: " + currentPosition);
            return;
        } else {
            System.out.println("There were planes on your track. You crashed.");
            result = false;
            return;
        } 

    } else if (speed > orangeMarker) {
        // Move 2 steps
        if (checkPlanesOnTrack(planesOnTrack, currentPosition + 1) &&
            checkPlanesOnTrack(planesOnTrack, currentPosition + 2)) {
            currentPosition += 2;
            result = true;
            System.out.println("Plane moves 2 steps. Current position: " + currentPosition);
            return;
        } else {
            System.out.println("There were planes on your track. You crashed.");
            result = false;
            return;
        }
    }

    }



    public boolean checkPlanesOnTrack(ArrayList<Integer> planesOnTrack, int currentPosition){
        if(planesOnTrack.get(currentPosition) != 0){
         System.out.println("There were planes on your track. You crashed.");
         return false;
        }
        else{
         return true;
        }
     }

    public boolean checkWinLossConditionForEngine(ArrayList<Integer> planesOnTrack){

        if (currentPosition == airportLocation && speed >= blueMarker) {
            System.out.println("You lost! You overshoot the airport.");
            return false;  
        }
        if(result==false) {
            return false;
        }

        return true;
    }


    public int getCurrentPosition(){
        return currentPosition;
    }

    public int getSpeed() {
        return speed;
    }

    public Field getPilotField() {
        return pilotField;
    }

    public Field getCoPilotField() {
        return coPilotField;
    }

    public int getBlueMarker(){
        return blueMarker;
    }

    public int getOrangeMarker(){
        return orangeMarker;
    }

    public void resetFields() {
        pilotField.resetField();  
        coPilotField.resetField();   
    }
    public boolean getResultOfUpdatePosition(){
        return result;
    }

    public void setCurrentPosition(int currentPosition) {
        this.currentPosition = currentPosition;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
}

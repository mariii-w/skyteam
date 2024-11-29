package model;

import java.util.ArrayList;

public class Airplane {
    private Altitude altitude;
    private Axis axis;
    private Engine engine;
    private CoffeeManager coffee;
    private LandingGear landingGears;
    private Flap flaps;
    private Brake brakes;
    private Radio radio;
    private Dice dice;

    public Airplane(){
        altitude = new Altitude();
        axis =  new Axis();
        engine = new Engine();
        landingGears = new LandingGear();
        brakes = new Brake();
        flaps = new Flap();
        coffee = new CoffeeManager();
    }

    public void adjustSpeed(int pilotDice, int coPilotDice, ArrayList<Integer> planesOnTrack){
        engine.placePilotDice(pilotDice);
        engine.placeCoPilotDice(coPilotDice);
        engine.adjustSpeed(planesOnTrack, this);
    }

    public void adjustTilt(int pilotDice, int coPilotDice){
        axis.adjustTilt(pilotDice, coPilotDice);
    }

    public void deployBrakes(int pilotInput){
        brakes.deployBrakes(pilotInput);
    }

    public void deployLandingGear(int pilotInput){
        landingGears.deployLandingGear(pilotInput, this);
    }

    public void deployFlaps(int coPilotInput){
        flaps.deployFlaps(coPilotInput, this);
    }

    public void useCoffeeTokenAndAdjust(){

    }
    public Engine getEngine(){
        return engine;
    }
    public Axis getAxis(){
        return axis;
    }
    public Altitude getAltitude(){
        return altitude;
    }
    public LandingGear getLandingGears() { 
        return landingGears; 
    }

    public Brake getBrakes() { 
        return brakes; 
    }

    public Flap getFlaps() { 
        return flaps; 
    }

    public CoffeeManager getCoffee(){
        return coffee;
    }

    public boolean checkAirplaneConditions(){ //checking for every Round, not end Round (we have a seperate function)
        if(axis.getCurrentTilt() == -1){ 
            System.out.println("The plane has spun and crashed!");
            return false;
        }
        if(!engine.checkWinLossConditionForEngine(radio.getPlanesOnTrack())){
            return false;
        }
        return true;
    }
}

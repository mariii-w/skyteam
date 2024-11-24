package model;
public class Pilot extends Player{
    private Radio radio;

    public Pilot(String name){
        super(name, "Pilot");
        radio = new Radio();
    }

    public void activateLandingGear(int diceValue){
        airplane.getLandingGears().deployLandingGear(diceValue, airplane);
    }
    public void applyBrakes(int diceValue){
        airplane.getBrakes().deployBrakes(diceValue);
    }
    public void useRadio(){

    }
}

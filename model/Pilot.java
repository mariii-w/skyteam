package model;
public class Pilot extends Player{
    private LandingGear landingGears;
    private Brake brakes;
    private Radio radio;

    public Pilot(String name){
        super(name, "Pilot");
        landingGears = new LandingGear();
        brakes = new Brake();
        radio = new Radio();
    }

    public void activateLandingGear(){

    }
    public void applyBrakes(){

    }
    public void useRadio(){

    }
    public LandingGear getLandingGear(){
        return landingGears;
    }
    public Brake getBrakes(){
        return brakes;
    }
   
}

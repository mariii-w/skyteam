package model;
public class Airplane {
    private Altitude altitude;
    private Axis axis;
    private Engine engine;
    private CoffeeManager coffee;
    private LandingGear landingGears;
    private Flap flaps;
    private Brake brakes;
    private Radio radio;

    public Airplane(){
        altitude = new Altitude();
        axis =  new Axis();
        engine = new Engine();
        landingGears = new LandingGear();
        brakes = new Brake();
        flaps = new Flap();
        coffee = new CoffeeManager();
    }

    public void adjustAltitude(){

    }
    public void adjustSpeed(){

    }
    public void ajustTilt(){

    }
    public void moveToPosition(){

    }
    public void updateSpeedGauge(){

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
    public LandingGear getLandingGears() { return landingGears; }
    public Brake getBrakes() { return brakes; }
    public Flap getFlaps() { return flaps; }
    public CoffeeManager getCoffee(){
        return coffee;
    }
    public CoffeeManager getCoffee(){
        return coffee;
    }
    public CoffeeManager getCoffee(){
        return coffee;
    }
}

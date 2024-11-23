package model;
public class CoPilot extends Player{
    private Flap flaps;
    private Radio radio1;
    private Radio radio2;

    public CoPilot(String name){
        super(name, "CoPilot");
        flaps = new Flap();
        radio1 = new Radio();
        radio2 = new Radio();
    }

    public void useRadio1(){

    }
    public void useRadio2(){

    }
    public void adjustFlaps(){

    }

    public Flap getFlaps(){
        return flaps;
    }

}

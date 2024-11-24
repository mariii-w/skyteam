package model;
public class CoPilot extends Player{
    private Radio radio1;
    private Radio radio2;

    public CoPilot(String name){
        super(name, "CoPilot");
        radio1 = new Radio();
        radio2 = new Radio();
    }

    public void useRadio1(){
    }
    public void useRadio2(){

    }
    public void adjustFlaps(int diceValue){
        airplane.getFlaps().deployFlaps(diceValue, airplane);
    }
}

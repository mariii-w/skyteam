package model;
public class Pilot extends Player{
    private Radio radio;

    public Pilot(String name, Airplane airplane){
        super(name, "Pilot");
        this.airplane = airplane;
        radio = new Radio(1);
    }

    public void activateLandingGear(int diceValue){
        airplane.getLandingGears().deployLandingGear(diceValue, airplane);
    }
    public void applyBrakes(int diceValue){
        airplane.getBrakes().deployBrakes(diceValue);
    }
    public void useRadio(int currentPosition){
        int chosenField = 0; //pilot only has one radio field
        radio.useRadio(currentPosition, dices.get(0).getDiceValue() , chosenField); //i assumed he places the first dice in the radio field, ill change this in place dice logic
    }
}

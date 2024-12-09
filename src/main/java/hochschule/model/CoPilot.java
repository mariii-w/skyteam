package hochschule.model;
import java.util.ArrayList;
import java.util.Scanner;

public class CoPilot extends Player{
    private Radio radio;

    public CoPilot(String name, Airplane airplane){
        super(name, "CoPilot", airplane);
        this.airplane=airplane;
        radio = new Radio(2);
    }

    public void placeDice(int diceValue, String playerInput, int fieldChoice) {
        boolean validPlacement = false;
        while (!validPlacement) {
            switch (playerInput.toLowerCase()) {
                case "engine":
                    Field coPilotEngineField = airplane.getEngine().getCoPilotField();
                    if (coPilotEngineField.isFilled()) {
                        System.out.println("Cannot place dice on the Engine. It's already occupied.");
                    } else {
                        airplane.getEngine().placeCoPilotDice(diceValue);  
                        validPlacement = true;
                    }
                    Field pilotEngineField = airplane.getEngine().getPilotField();

                    if (pilotEngineField.isFilled()) {
                        airplane.adjustSpeed();  
                    }
                    break;
    
                case "axis":
                    Field coPilotAxisField = airplane.getAxis().getCoPilotAxisField();

                    if (coPilotAxisField.isFilled()) {
                        System.out.println("Cannot place dice on the Axis. It's already occupied.");
                        return;

                    } else {
                        airplane.getAxis().placeCoPilotDice(diceValue);  
                        validPlacement = true;
                    }

                    Field pilotAxisField = airplane.getAxis().getPilotAxisField();
                    if (pilotAxisField.isFilled()) {
                        airplane.adjustTilt();  
                    }
                    break;
    
                case "radio":
                    getRadio().useRadio(airplane.getEngine().getCurrentPosition(),diceValue,fieldChoice,airplane.getPlanesOnTrack());
                    validPlacement = true;
                    break;
    
                case "flaps":
                    boolean allFlapsOccupied = true;
    
                    for(Field flapField : airplane.getFlaps().getFlapsFields()){
                        if(!flapField.isFilled()){
                            allFlapsOccupied = false;
                            break;
                        }
                    }

                    if(allFlapsOccupied){
                        System.out.println("All flap fields are already occupied.");
                        return;
                    } else {
                        airplane.deployFlaps(diceValue, fieldChoice);
                        validPlacement = true;
                    }
                    break;
    
                case "coffee":
                    
                    if (airplane.getConcentration().getCoffeeFields().get(0).isFilled() && airplane.getConcentration().getCoffeeFields().get(1).isFilled() && airplane.getConcentration().getCoffeeFields().get(2).isFilled()) {
                        System.out.println("All coffee fields are already filled.");
                        return;

                    } else {
                        coffeeTokens.setQuantity(coffeeTokens.getQuantity() + 1);
                        airplane.fillCoffeeFields(diceValue);
                        validPlacement = true;
                    }
                    break;
    
                default:
                    System.out.println("Invalid input. Read the rules first, FOOL!");
                    Scanner scanner2 = new Scanner(System.in);
                    System.out.println("Where do you want to place your dice?");
                    System.out.println("Available options: engine, axis, radio, flaps, coffee");
                    playerInput = scanner2.next().toLowerCase(); 
                    break;
            }
        }
    }
    //I feel this function is useless cause you guys have edited FieldChoice into the PlaceDice method
    /*
    public void useRadio(int currentPosition, int diceValue){
        Scanner scanner = new Scanner(System.in);

        System.out.println("CoPilot, choose a field (0 or 1): ");
        int chosenField = scanner.nextInt();

        while (chosenField != 0 && chosenField != 1) {
            System.out.println("Invalid choice. Please choose field 0 or 1:");
            chosenField = scanner.nextInt();
        }

        radio.useRadio(currentPosition, diceValue, chosenField, airplane.getPlanesOnTrack()); //assuming the first dice is put on radio field.., will change this later
    }

     */

    public boolean hasDicesOnRequiredFields(){
        return airplane.getEngine().getCoPilotField().getPlacedDice() != null && airplane.getAxis().getCoPilotAxisField().getPlacedDice() != null;
    } 

    public Radio getRadio(){
        return radio;
    }
}

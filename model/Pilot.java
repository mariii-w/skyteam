package model;
import java.util.Scanner;
public class Pilot extends Player{
    private Radio radio;

    public Pilot(String name, Airplane airplane){
        super(name, "Pilot", airplane);
        radio = new Radio(1);
    }

    public void placeDice(int diceValue, String playerInput){
        switch (playerInput.toLowerCase()) {
            case "engine":
                if (airplane.getEngine().getPilotDice() != 0) {
                    System.out.println("Cannot place dice on the Engine. It's already occupied.");
                } else {
                    airplane.getEngine().placePilotDice(diceValue);
                }
                break;
                
            case "axis":
                if (airplane.getAxis().getPilotDice() != 0) {
                    System.out.println("Cannot place dice on the Axis. It's already occupied.");
                } else {
                    airplane.getAxis().placePilotDice(diceValue);
                } 
                break;

            case "radio":
                radio.useRadio(airplane.getEngine().getCurrentPosition(), diceValue , 0);
                break;

            case "landing gears":
                boolean[] gearStatus = airplane.getLandingGears().getLandingGearStatus();

                if (gearStatus[0] && gearStatus[1] && gearStatus[2]) {
                    System.out.println("All landing gear fields are already occupied.");
                }  
                else{
                    activateLandingGear(diceValue);
                }
                break;

            case "brake":
                boolean[] brakeStatus = airplane.getBrakes().getBrakeStatus(); 

                if (brakeStatus[0] && brakeStatus[1] && brakeStatus[2]) {
                    System.out.println("All brake fields are already occupied.");
                } else {
                    applyBrakes(diceValue);
                }
                break;

            case "coffee": 
                if (airplane.getCoffee().getCoffeeFields()[0] && airplane.getCoffee().getCoffeeFields()[1] && airplane.getCoffee().getCoffeeFields()[2]) {
                    System.out.println("All coffee fields are already filled.");
                }
                else{
                    coffeeTokens.setQuantity(coffeeTokens.getQuantity()+1);
                    airplane.getCoffee().fillCoffeeFields();
                }
                System.out.println("Do you want to use any of your tokens?");

                Scanner scanner = new Scanner(System.in);
                String input = scanner.nextLine().toLowerCase();

                if (input.equals("yes")) {
                    if (coffeeTokens.getQuantity() > 0) {
                        int dice;
                        do {
                            System.out.println("Choose a dice from range 1-4");
                            dice = scanner.nextInt() + 1;
                        } while (dice < 1 || dice > 4);
                        coffeeTokens.useCoffeeToken(this.dices.get(dice));
                    } else {
                        System.out.println("You don't have any coffee tokens left to use.");
                    }
                } else if (input.equals("no")) {
                    System.out.println("You chose not to use a coffee token now.");
                } else {
                    System.out.println("Invalid input. Please enter 'yes' or 'no'.");
                }
                break;

            default:
                System.out.println("Invalid input. Read the rules first, FOOL!");
                break;
                }
    }

    public boolean hasDicesOnRequiredFields(){
        return airplane.getEngine().getPilotDice() != 0 && airplane.getAxis().getPilotDice() != 0;
    } 

    public void activateLandingGear(int diceValue){
        airplane.getLandingGears().deployLandingGear(diceValue, airplane);
    }

    public void applyBrakes(int diceValue){
        airplane.getBrakes().deployBrakes(diceValue);
    }

    public Radio getRadio(){
        return radio;
    }
}

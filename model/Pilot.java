package model;
import java.util.ArrayList;
import java.util.Scanner;
public class Pilot extends Player{
    private Radio radio;

    public Pilot(String name, Airplane airplane){
        super(name, "Pilot", airplane);
        radio = new Radio(1);
    }

    public void placeDice(int diceValue, String playerInput) {
        boolean validPlacement = false;
        //to track if they both put dice on their field so i can call the mutual function
        boolean pilotPlacedEngine = false;
        boolean coPilotPlacedEngine = false;
    
        
        boolean pilotPlacedAxis = false;
        boolean coPilotPlacedAxis = false;

        while (!validPlacement) {
            switch (playerInput.toLowerCase()) {
                case "engine":
                    if (airplane.getEngine().getPilotDice() != 0) {
                        System.out.println("Cannot place dice on the Engine. It's already occupied.");
                    } else {
                        airplane.getEngine().placePilotDice(diceValue);
                        pilotPlacedEngine = true;
                        validPlacement = true;
                    }
                    if(airplane.getEngine().getCoPilotDice()!=0){
                        airplane.adjustSpeed();
                    }
                    break;
    
                case "axis":
                    if (airplane.getAxis().getPilotDice() != 0) {
                        System.out.println("Cannot place dice on the Axis. It's already occupied.");
                    } else {
                        airplane.getAxis().placePilotDice(diceValue);
                        validPlacement = true;
                    }

                    if(airplane.getAxis().getCoPilotDice()!=0){
                        airplane.adjustTilt();
                    }

                    break;
    
                case "radio":
                    radio.useRadio(airplane.getEngine().getCurrentPosition(), diceValue, 0, airplane.getPlanesOnTrack());
                    validPlacement = true;
                    break;
    
                case "landing gears":
                    boolean[] gearStatus = airplane.getLandingGears().getLandingGearStatus();
    
                    if (gearStatus[0] && gearStatus[1] && gearStatus[2]) {
                        System.out.println("All landing gear fields are already occupied.");
                    } else {
                        activateLandingGear(diceValue);
                        validPlacement = true;
                    }
                    break;
    
                case "brake":
                    boolean[] brakeStatus = airplane.getBrakes().getBrakeStatus();
    
                    if (brakeStatus[0] && brakeStatus[1] && brakeStatus[2]) {
                        System.out.println("All brake fields are already occupied.");
                    } else {
                        applyBrakes(diceValue);
                        validPlacement = true;
                    }
                    break;
    
                case "coffee":
                    if (airplane.getCoffee().getCoffeeFields()[0] && airplane.getCoffee().getCoffeeFields()[1] && airplane.getCoffee().getCoffeeFields()[2]) {
                        System.out.println("All coffee fields are already filled.");
                    } else {
                        coffeeTokens.setQuantity(coffeeTokens.getQuantity() + 1);
                        airplane.fillCoffeeFields();
                        
                        System.out.println("Do you want to use any of your tokens? (yes/no)");
    
                        Scanner scanner = new Scanner(System.in);
                        String input = scanner.nextLine().toLowerCase();
    
                        while (!input.equals("yes") && !input.equals("no")) {
                            System.out.println("Invalid input. Please enter 'yes' or 'no'.");
                            input = scanner.nextLine().toLowerCase(); // ask again
                        }
    
                        if (input.equals("yes")) {
                            if (coffeeTokens.getQuantity() > 0) {
                                ArrayList<Dice> unassignedDice = getUnassignedDice();
                                if (unassignedDice.size() > 0) {
                                    System.out.println("Choose a dice from range 1-" + unassignedDice.size());
                                    int diceIndex;
                                    do {
                                        diceIndex = scanner.nextInt() - 1; // adjust to 0-based index
                                    } while (diceIndex < 0 || diceIndex >= unassignedDice.size());
    
                                    coffeeTokens.useCoffeeToken(unassignedDice.get(diceIndex));
                                }
                            }
                        } else if (input.equals("no")) {
                            System.out.println("You chose not to use a coffee token now.");
                        }
                        validPlacement = true;
                    }
                    break;
    
                default:
                    System.out.println("Invalid input. Read the rules first, FOOL!");
                    // ask again for valid input
                    Scanner scanner = new Scanner(System.in);
                    System.out.println("Where do you want to place your dice?");
                    System.out.println("Available options: engine, axis, radio, landing gears, brake, coffee");
                    playerInput = scanner.next().toLowerCase(); // ask again
                    break;
            }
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

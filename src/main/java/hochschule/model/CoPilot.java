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

    public void placeDice(int diceValue, String playerInput) {
        boolean validPlacement = false;
        while (!validPlacement) {
            switch (playerInput.toLowerCase()) {
                case "engine":
                    if (airplane.getEngine().getCoPilotDice() != 0) {
                        System.out.println("Cannot place dice on the Engine. It's already occupied.");
                    } else {
                        airplane.getEngine().placeCoPilotDice(diceValue);
                        validPlacement = true;
                    }
                    if(airplane.getEngine().getPilotDice()!=0){
                        airplane.adjustSpeed();
                    }
                    break;
    
                case "axis":
                    if (airplane.getAxis().getCoPilotDice() != 0) {
                        System.out.println("Cannot place dice on the Axis. It's already occupied.");
                    } else {
                        airplane.getAxis().placeCoPilotDice(diceValue);
                        validPlacement = true;
                    }
                    if(airplane.getAxis().getPilotDice()!=0){
                        airplane.adjustTilt();
                    }
                    break;
    
                case "radio":
                    useRadio(airplane.getEngine().getCurrentPosition(), diceValue);
                    validPlacement = true;
                    break;
    
                case "flaps":
                    boolean[] flapStatus = airplane.getFlaps().getFlapsStatus();
    
                    if (flapStatus[0] && flapStatus[1] && flapStatus[2] && flapStatus[3]) {
                        System.out.println("All flap fields are already occupied.");
                    } else {
                        adjustFlaps(diceValue);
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
                    Scanner scanner2 = new Scanner(System.in);
                    System.out.println("Where do you want to place your dice?");
                    System.out.println("Available options: engine, axis, radio, flaps, coffee");
                    playerInput = scanner2.next().toLowerCase(); 
                    break;
            }
        }
    }
    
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

    public boolean hasDicesOnRequiredFields(){
        return airplane.getEngine().getCoPilotDice() != 0 && airplane.getAxis().getCoPilotDice() != 0;
    } 
    
    public void adjustFlaps(int diceValue){
        airplane.getFlaps().deployFlaps(diceValue, airplane);
    }
    public Radio getRadio(){
        return radio;
    }
}

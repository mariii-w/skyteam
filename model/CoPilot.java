package model;
import java.util.Scanner;

public class CoPilot extends Player{
    private Radio radio;

    public CoPilot(String name, Airplane airplane){
        super(name, "CoPilot", airplane);
        this.airplane=airplane;
        radio = new Radio(2);
    }


    public void placeDice(int diceValue, String playerInput){
        switch (playerInput.toLowerCase()) {
            case "engine":
                if (airplane.getEngine().getCoPilotDice() != 0) {
                    System.out.println("Cannot place dice on the Engine. It's already occupied.");
                } else {
                    airplane.getEngine().placeCoPilotDice(diceValue);
                }
                break;

            case "axis":
                if (airplane.getAxis().getCoPilotDice() != 0) {
                    System.out.println("Cannot place dice on the Axis. It's already occupied.");
                } else {
                    airplane.getAxis().placeCoPilotDice(diceValue);
                }
                break;

            case "radio":
                useRadio(airplane.getEngine().getCurrentPosition(), diceValue);
                break;

            case "flaps":
                boolean[] flapStatus = airplane.getFlaps().getFlapsStatus();

                if (flapStatus[0] && flapStatus[1] && flapStatus[2] && flapStatus[3]) {
                    System.out.println("All brake fields are already occupied.");
                } else {
                    adjustFlaps(diceValue);
                }
                break;

            case "coffee": //this contains just filling coffee fields, not using coffee tokens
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
    public void useRadio(int currentPosition, int diceValue){
        Scanner scanner = new Scanner(System.in);

        System.out.println("CoPilot, choose a field (0 or 1): ");
        int chosenField = scanner.nextInt();

        while (chosenField != 0 && chosenField != 1) {
            System.out.println("Invalid choice. Please choose field 0 or 1:");
            chosenField = scanner.nextInt();
        }

        radio.useRadio(currentPosition, diceValue, chosenField); //assuming the first dice is put on radio field.., will change this later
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

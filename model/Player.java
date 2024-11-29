package model;
import java.util.ArrayList;

public abstract class Player {
    protected String name;
    protected String role;
    protected Token coffeeTokens;
    protected ArrayList<Dice> dices;
    protected Airplane airplane;

    public Player(String name, String role){
        this.name = name;
        this.role = role;
        coffeeTokens = new Token("Coffee", 0);
        dices = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            Dice dice = new Dice(); 
            dice.rollDice();
            dices.add(dice);
        }
    }

    public void rerollDice(){
        dices = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            Dice dice = new Dice();
            dice.rollDice();
            dices.add(dice);
        }
    }


    public abstract void placeDice(int diceValue, String playerInput);

    public void displayUnassignedDice() {
        System.out.println("Unassigned dices: ");
        for (int i = 0; i < dices.size(); i++) {
            Dice dice = dices.get(i);
            if (!dice.isAssigned()) {  // check if the dice is unassigned
                System.out.println(dice.getDiceValue() + " ");
            }
        }
        System.out.println();
    }

    public ArrayList<Dice> getDices(){
        return dices;
    }
    
    public ArrayList<Dice> getUnassignedDice() {
        ArrayList<Dice> unassignedDices = new ArrayList<>();
        for (Dice dice : dices) {
            if (!dice.isAssigned()) {  // Assuming the 'isAssigned' method checks the status
                unassignedDices.add(dice);
            }
        }
        return unassignedDices;
    }


}
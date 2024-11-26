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


    public abstract void placeDice(int diceValue, String playerInput);

    
   /*  public <T> void placeDice(int diceValue, T instance, java.util.function.Consumer<T> setter){
        setter.accept(instance);
    } */

    public ArrayList<Dice> getDices(){
        return dices;
    }


    // public boolean placeDice(Player player, Placeholder placeholder , int placePos, int numthDice){
        /*
        if(placeholder.name.equals("gear")){
            System.out.println("Checking conditions for landing gear:");
            System.out.println("Dice value: " + diceValue);
            System.out.println("Required value at position " + position + ": " + placeholder.requiredDiceValue[position]);
            System.out.println("Role: " + role + ", Required Role: " + placeholder.requiredRole);
            System.out.println("Placed Dice at position " + position + ": " + placeholder.placedDice[position]);
        }
        return "yeah";

         */
           /*
            System.out.println("Dice placed successfully in " + placeholder.name);
            System.out.println("Dice value: " + player.dice[numthDice]);
            System.out.println("Required value at position " + placePos + ": " + placeholder.requiredDiceValue[placePos]);
            System.out.println("Role: " + role + ", Required Role: " + placeholder.requiredRole);
            System.out.println("Placed Dice at position " + placePos + ": " + placeholder.placedDice[placePos]);

             */

        /*if(placeholder.requiredRole.equals("none")  && placeholder.placedDice[placePos] == -1){
            placeholder.placedDice[placePos] = player.dice[numthDice];
            System.out.println("Dice placed successfully in " + placeholder.name);
            System.out.println("Dice placed successfully in " + placeholder.name);
            System.out.println("Dice value: " + player.dice[numthDice]);
            System.out.println("Required value at position " + placePos + ": " + placeholder.requiredDiceValue[placePos]);
            System.out.println("Role: " + player.role + ", Required Role: " + placeholder.requiredRole);
            System.out.println("Placed Dice at position " + placePos + ": " + placeholder.placedDice[placePos]);
            return true;
        }
        if(placeholder.name.equals("gear") && (player.dice[numthDice]==placeholder.requiredDiceValue[placePos] || player.dice[numthDice]==placeholder.requiredDiceValue[placePos] -1 ) && player.role.equals(placeholder.requiredRole) &&  placeholder.placedDice[placePos] == -1){
            placeholder.placedDice[placePos] = player.dice[numthDice];
            System.out.println("Dice placed successfully in " + placeholder.name);
            System.out.println("Dice placed successfully in " + placeholder.name);
            System.out.println("Dice value: " + player.dice[numthDice]);
            System.out.println("Required value at position " + placePos + ": " + placeholder.requiredDiceValue[placePos]);
            System.out.println("Role: " + player.role + ", Required Role: " + placeholder.requiredRole);
            System.out.println("Placed Dice at position " + placePos + ": " + placeholder.placedDice[placePos]);
            return true;
        }

        if(placeholder.name.equals("flaps") && player.role.equals(placeholder.requiredRole) && placeholder.placedDice[placePos] == -1 && (player.dice[numthDice]==placeholder.requiredDiceValue[placePos] || player.dice[numthDice]==placeholder.requiredDiceValue[placePos] -1 )){

            placeholder.placedDice[placePos] = player.dice[numthDice];
            System.out.println("Dice placed successfully in " + placeholder.name);
            System.out.println("Dice value: " + player.dice[numthDice]);
            System.out.println("Required value at position " + placePos + ": " + placeholder.requiredDiceValue[placePos]);
            System.out.println("Role: " + player.role + ", Required Role: " + placeholder.requiredRole);
            System.out.println("Placed Dice at position " + placePos + ": " + placeholder.placedDice[placePos]);
            return true;
        }
        if(placeholder.name.equals("break") && player.role.equals(placeholder.requiredRole) && placeholder.placedDice[placePos] == -1 && player.dice[numthDice]==placeholder.requiredDiceValue[placePos]){
            placeholder.placedDice[placePos] = player.dice[numthDice];
            System.out.println("Dice placed successfully in " + placeholder.name);
            System.out.println("Dice placed successfully in " + placeholder.name);
            System.out.println("Dice value: " + player.dice[numthDice]);
            System.out.println("Required value at position " + placePos + ": " + placeholder.requiredDiceValue[placePos]);
            System.out.println("Role: " + player.role + ", Required Role: " + placeholder.requiredRole);
            System.out.println("Placed Dice at position " + placePos + ": " + placeholder.placedDice[placePos]);
            return true;
        }
        System.out.println("Invalid placeholder name: " + placeholder.name);
        System.out.println("Dice value: " + player.dice[numthDice]);
        System.out.println("Required value at position " + placePos + ": " + placeholder.requiredDiceValue[placePos]);
        System.out.println("Role: " + player.role + ", Required Role: " + placeholder.requiredRole);
        System.out.println("Placed Dice at position " + placePos + ": " + placeholder.placedDice[placePos]);
        return false;
    }
    */
}

package model;

import java.util.Scanner;

public class Token {
    private String type;
    private int quantity;

    public Token(String type, int quantity){
        this.type=type;
        this.quantity = quantity;
    }

    public void useCoffeeToken(Dice dice){
        if(quantity> 0){
            dice.modifyValue();
            quantity--;
            System.out.println("You used one of the Coffee Tokens.");
        }
    }

    public void useRerollToken(Dice[] unplacedDice){
        if(quantity > 0){
            Scanner scanner =  new Scanner(System.in);

            System.out.println("You have " + quantity + " reroll tokens.");
            System.out.println("How many dice would you like to reroll?");

            int rerollCount = scanner.nextInt();
            scanner.nextLine();

            if(rerollCount > 0 && rerollCount <= unplacedDice.length){
                for(int i = 0; i < rerollCount; i++){
                    System.out.println("Rerolling dice " + (i + 1));
                    unplacedDice[i].rollDice();
                    System.out.println("New value: " + unplacedDice[i].getDiceValue());
                }

                quantity--;
                System.out.println("The reroll token was used. Remaining: " + quantity);
            } else{
                System.err.println("Invalid amount of dice to reroll. No tokens used.");
            }
        } else{
            System.out.println("No reroll tokens available.");
        }
    }

    //setters & getters
    public void setQuantity(int quantity){
        this.quantity=quantity;
    }

    public int getQuantity(){
        return quantity;
    }
}

package model;

import java.util.ArrayList;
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

    public void useRerollToken(ArrayList<Dice> selectedDice){
        if(quantity > 0){
            if (selectedDice.size() > 0) {
                for (Dice dice : selectedDice) {
                    dice.rollDice(); 
                    System.out.println("Rerolled dice with new value: " + dice.getDiceValue());
                }
    
            } else {
                System.out.println("No dice selected to reroll.");
            }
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

package model;

import java.util.Random;

public class Dice {
    private int value;


    public int rollDice() {
       Random random = new Random();
       value = random.nextInt(6) + 1;
       return value;
    }

    public int reRollDice() {
        Random random = new Random();               // I don't think now we need reRoll dice method at all.
        value = random.nextInt(6) + 1;       // If this.dice is targeted during reroll we know it's only this dice
        return value;                               // So we can just call roll method again to change the value.
    }

    public int getDiceValue() {
        return value;
    }

}
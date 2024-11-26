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
        Random random = new Random();
        value = random.nextInt(6) + 1;
        return value;
    }

    public int getDiceValue() {
        return value;
    }

}
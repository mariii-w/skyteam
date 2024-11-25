package model;

import java.util.Random;

public class Dice {
    private int value;


    public int[] rollDice() {
       Random random = new Random();
        return random.nextInt(6) + 1;

    }

    public void reRollDice(int n) {
        int randomDiceValue = (int) ((Math.random() * 6) +1);
        diceValues[n] = randomDiceValue;
    }

    public int getDiceValue() {
        return value;
    }

}
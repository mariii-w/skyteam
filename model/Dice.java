package model;

public class Dice {
    private int[] diceValues;

    public Dice() {
        diceValues = new int[4];
    }

    public int[] rollDice() {
        for (int i = 0; i < 4; i++){
            int randomDiceValue = (int) ((Math.random() * 6) +1);
            diceValues[i] = randomDiceValue;
        }

        return diceValues;
    }

    public void reRollDice(int n) {
        int randomDiceValue = (int) ((Math.random() * 6) +1);
        diceValues[n] = randomDiceValue;
    }

    public int[] getDiceValues() {
        return diceValues;
    }

}
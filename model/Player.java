package model;
public class Player {
    protected String name;
    protected String role;
    protected Airplane airplane;
    protected Token coffeeTokens;
    protected Dice dice;

    public Player(String name, String role){
        this.name = name;
        this.role = role;
        airplane = new Airplane();
        coffeeTokens = new Token("Coffee");
        dice = new Dice().rollDice();
    }

    public Airplane getAirplane() {
        return airplane;
    }
    
    public void placeDice(int diceValue, int Placeholder){

    }
}

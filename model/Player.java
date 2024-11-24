package model;
public class Player {
    protected String name;
    protected String role;
    protected Airplane airplane;
    protected Token[] coffeeTokens;
    protected Dice[] dices;

    public Player(String name, String role){
        this.name = name;
        this.role = role;
        airplane = new Airplane();
        coffeeTokens = new Token[3];
        dices = new Dice[4];
    }

    public void placeDice(){

    }
}

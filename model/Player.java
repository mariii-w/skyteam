package model;
public class Player {
    protected String name;
    protected String role;
    protected Airplane airplane;
    protected Token[] coffeeTokens;
    protected Dice[] dices;

    public Player(){
        this.name="Unknown";
        this.role= "Unknown";
        airplane=new Airplane();
        coffeeTokens=new Token[3];
        dices= new Dice[4];
    }

    public void placeDice(){

    }
}

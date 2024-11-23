package model;
public class Round {
    private int turnsLeft;
    private Player[] players;
    private int currentPlayerIndex;

    public Round(Player pilot, Player coPilot){
        turnsLeft=4;
        players[0]=pilot;
        players[1]=coPilot;
        currentPlayerIndex=0;
    }

    public void playRound(){

    }

    public void playTurn(){

    }

    public void switchPlayer(){

    }

    public void checkRoundConditions(){

    }

    public void endRound(){

    }

}

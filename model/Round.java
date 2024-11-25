package model;
public class Round {
    private int turnsLeft;
    private Player[] players;
    private int currentPlayerIndex;
    private Game game;

    public Round(Player pilot, Player coPilot, Game game){
        turnsLeft=4;
        players[0]=pilot;
        players[1]=coPilot;
        currentPlayerIndex=0;
        this.game=game;
    }

    public void playRound(){

    }

    public void playTurn(){

    }

    public void switchPlayer(){

    }

    public void checkRoundConditions(){

        // logic to check if you can progress to next round

        game.nextRound();
    }


}

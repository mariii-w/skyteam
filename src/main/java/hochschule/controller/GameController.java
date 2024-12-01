package hochschule.controller;

import hochschule.model.Airplane;
import hochschule.view.GameView;

public class GameController {
    private Airplane airplaneModel;
    private GameView view;

    public GameController(Airplane airplaneModel, GameView view){
        this.airplaneModel = airplaneModel;
        this.view = view;
    }

    public void startGame(){
        // Initial values to display on screen.
    }
}

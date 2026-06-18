package controller;

import javafx.scene.input.MouseEvent;
import model.App;
import view.MainMenu;

public class ScoreBoardController {

    public void goToMainMenu(MouseEvent mouseEvent) throws Exception {
        new MainMenu().start(App.getStage());
    }
}

package controller;

import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.input.MouseEvent;
import model.App;
import model.Game;
import view.*;
import view.SettingMenu;

import java.io.IOException;


public class MainMenuController {
    private static final String APP_STATE_FILE = "appState.ser";

    public void goToProfileMenu(MouseEvent mouseEvent) throws Exception {
        new ProfileMenu().start(App.getStage());
    }

    public void startNewGame(MouseEvent mouseEvent) throws Exception {
        Game newGame = new Game(App.getLoggedInUser().getSetting());
        newGame.startGame();
        App.getLoggedInUser().setCurrentGame(newGame);
        GameLauncher gameLauncher = new GameLauncher();
        gameLauncher.start(App.getStage());
    }

    public void exitGame(MouseEvent mouseEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText("Are you Sure?");
        alert.showAndWait();
        if (alert.getResult() == ButtonType.OK) {
            try {
                App.saveAppState(APP_STATE_FILE);
            } catch (IOException e) {
                e.printStackTrace();
            }
          Platform.exit();
        }
    }

    public void goToSettingMenu(MouseEvent mouseEvent) throws Exception{
        new SettingMenu().start(App.getStage());
    }

    public void continueGame(MouseEvent mouseEvent) throws Exception{
        if (App.getLoggedInUser().getCurrentGame() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("You dont have any saved game.");
            alert.showAndWait();
        } else {
            GameLauncher gameLauncher = new GameLauncher();
            gameLauncher.start(App.getStage());
        }
    }

    public void goToScoreBoard(MouseEvent mouseEvent) throws Exception {
        new ScoreBoard().start(App.getStage());
    }
}

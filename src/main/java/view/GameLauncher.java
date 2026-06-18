package view;

import controller.GameController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import model.App;
import model.Game;
import model.Plane;
import model.User;


public class GameLauncher extends Application {
    private GameController controller = new GameController();
    private User loggedInUser = App.getLoggedInUser();
    private Game game = loggedInUser.getCurrentGame();
    private Plane plane = game.getPlane();
    private Pane pane = game.getPane();

    @Override
    public void start(Stage stage) throws Exception {
        if (pane.getScene() != null) {
            Scene oldScene = pane.getScene();
            oldScene.setRoot(new Pane());
        }

        Scene newScene = new Scene(pane);
        newScene.getStylesheets().add(GameLauncher.class.getResource("/CSS/Styles.css").toExternalForm());
        stage.setScene(newScene);

        if (App.getLoggedInUser() != null &&  App.getLoggedInUser().getSetting().isBlackAndWhite()) {
            ColorAdjust grayScale = new ColorAdjust();
            grayScale.setSaturation(-1);
            stage.getScene().getRoot().setEffect(grayScale);
        }

        stage.setTitle("Atomic Bomber");
        stage.centerOnScreen();
        pane.requestFocus();
        stage.show();
        game.getController().resumeGame(game);

        setOnKeyPressed();
    }

    private void setOnKeyPressed() {
        pane.setOnKeyPressed(KeyEvent -> {
            if (KeyEvent.getCode() == game.getSetting().getRightKeyCode()) {
                controller.moveRight(game);
            } else if (KeyEvent.getCode() == game.getSetting().getLeftKeyCode()) {
                controller.moveLeft(game);
            } else if (KeyEvent.getCode() == game.getSetting().getUpKeyCode()) {
                controller.moveUp(game);
            } else if (KeyEvent.getCode() == game.getSetting().getDownKeyCode()) {
                controller.moveDown(game);
            } else if (KeyEvent.getCode() == game.getSetting().getShootingBomb()) {
                controller.shootingBomb(game);
            } else if (KeyEvent.getCode() == game.getSetting().getShootingRadioActive()) {
                controller.shootingRadioActive(game);
            } else if (KeyEvent.getCode() == game.getSetting().getShootingCluster()) {
                controller.shootingClusterBomb(game);
            } else if (KeyEvent.getCode() == game.getSetting().getEarningRadioActiveBomb()) {
                controller.earningRadioActive(game);
            } else if (KeyEvent.getCode() == game.getSetting().getEarningCluster()) {
                controller.earningCluster(game);
            } else if (KeyEvent.getCode() == game.getSetting().getPassWave()) {
                controller.generateNextWave(game);
            } else if (KeyEvent.getCode() == game.getSetting().getFreezeMap()) {
                controller.freeze(game);
            } else if (KeyEvent.getCode() == game.getSetting().getIncreaseHp()) {
                controller.increaseHp(game);
            } else if (KeyEvent.getCode() == game.getSetting().getRandomTank()) {
                controller.generateRandomTank(game);
            }
        });
    }
}

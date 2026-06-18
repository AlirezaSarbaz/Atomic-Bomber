package controller;

import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import model.App;
import view.MainMenu;


public class SettingMenu {
    public void goToMainMenu(MouseEvent mouseEvent) throws Exception {
        new MainMenu().start(App.getStage());
    }
    public void changeDifficulty(String difficulty) {
        App.getLoggedInUser().getSetting().setDifficulty(difficulty);
    }

    public void changeMute(String newValue) {
        App.getLoggedInUser().getSetting().setMute(newValue);
    }

    public void changeBlackAndWhite(String newValue) {
        App.getLoggedInUser().getSetting().setBlackAndWhite(newValue);
    }

    public void changeRightMoveKeyCode(KeyCode t1) {
        App.getLoggedInUser().getSetting().setRightKeyCode(t1);
    }

    public void changeLeftMoveKeyCode(KeyCode t1) {
        App.getLoggedInUser().getSetting().setLeftKeyCode(t1);
    }

    public void changeUpMoveKeyCode(KeyCode t1) {
        App.getLoggedInUser().getSetting().setUpKeyCode(t1);
    }

    public void changeDownMoveKeyCode(KeyCode t1) {
        App.getLoggedInUser().getSetting().setDownKeyCode(t1);
    }

    public void changeShootingBombKeyCode(KeyCode t1) {
        App.getLoggedInUser().getSetting().setShootingBomb(t1);
    }

    public void changeClusterBombKeyCode(KeyCode t1) {
        App.getLoggedInUser().getSetting().setShootingCluster(t1);
    }

    public void changeRadioActiveKeyCode(KeyCode t1) {
        App.getLoggedInUser().getSetting().setShootingRadioActive(t1);
    }

    public void changeFreezeMapKeyCode(KeyCode t1) {
        App.getLoggedInUser().getSetting().setFreezeMap(t1);
    }

    public void changePassWaveKeyCode(KeyCode t1) {
        App.getLoggedInUser().getSetting().setPassWave(t1);
    }

    public void changeGainClusterKeyCode(KeyCode t1) {
        App.getLoggedInUser().getSetting().setEarningCluster(t1);
    }

    public void changeGainRadioActiveKeyCode(KeyCode t1) {
        App.getLoggedInUser().getSetting().setEarningRadioActiveBomb(t1);
    }

    public void changeGainHpKeyCode(KeyCode t1) {
        App.getLoggedInUser().getSetting().setIncreaseHp(t1);
    }

    public void changeRandomTankKeyCode(KeyCode t1) {
        App.getLoggedInUser().getSetting().setRandomTank(t1);
    }
}

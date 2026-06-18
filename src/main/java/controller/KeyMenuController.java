package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import model.Setting;

public class KeyMenuController {
    @FXML
    private Label label1;
    @FXML
    private Label label2;
    @FXML
    private Label label3;
    @FXML
    private Label label4;
    @FXML
    private Label label5;
    @FXML
    private Label label6;
    @FXML
    private Label label7;
    @FXML
    private Label label8;
    @FXML
    private Label label9;
    @FXML
    private Label label10;
    @FXML
    private Label label11;
    @FXML
    private Label label12;
    @FXML
    private Label label13;
    public void setLabels(Setting setting) {
        label1.setText("Right Move: " + setting.getRightKeyCode());
        label2.setText("Left Move: " + setting.getLeftKeyCode());
        label3.setText("Up Move: " + setting.getUpKeyCode());
        label4.setText("Down Move: " + setting.getDownKeyCode());
        label5.setText("Shooting Bomb: " + setting.getShootingBomb());
        label6.setText("Shooting Cluster: " + setting.getShootingCluster());
        label7.setText("Shooting Nuke: " + setting.getShootingRadioActive());
        label8.setText("Freeze Map: " + setting.getFreezeMap());
        label9.setText("Pass Wave: " + setting.getPassWave());
        label10.setText("Gain Cluster: " + setting.getEarningCluster());
        label11.setText("Gain Nuke: " + setting.getEarningRadioActiveBomb());
        label12.setText("Gain Hp: " + setting.getIncreaseHp());
        label13.setText("Random Tank: " + setting.getRandomTank());
    }
}

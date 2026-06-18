package model;

import javafx.scene.input.KeyCode;

import java.io.Serializable;

public class Setting implements Serializable {
    private static final long serialVersionUID = 1L;

    private KeyCode rightKeyCode;
    private KeyCode leftKeyCode;
    private KeyCode upKeyCode;
    private KeyCode downKeyCode;
    private KeyCode shootingBomb;
    private KeyCode shootingRadioActive;
    private KeyCode shootingCluster;
    private KeyCode freezeMap;
    private KeyCode earningCluster;
    private KeyCode earningRadioActiveBomb;
    private double speed;
    private double tankRadius;
    private double migRadius;
    private boolean isMute;
    private boolean isBlackAndWhite;
    private double tankRadiusDefault = 80;
    private double migRadiusDefault = 100;
    private double speedDefault = 0.3;
    private String difficulty;
    private KeyCode passWave;
    private KeyCode increaseHp;
    private KeyCode randomTank;

    public Setting() {
        this.isBlackAndWhite = false;
        this.rightKeyCode = KeyCode.D;
        this.leftKeyCode = KeyCode.A;
        this.upKeyCode = KeyCode.W;
        this.downKeyCode = KeyCode.S;
        this.shootingBomb = KeyCode.SPACE;
        this.shootingRadioActive = KeyCode.R;
        this.shootingCluster = KeyCode.C;
        this.freezeMap = KeyCode.TAB;
        this.earningCluster = KeyCode.CONTROL;
        this.earningRadioActiveBomb = KeyCode.G;
        this.speed = speedDefault;
        this.tankRadius = tankRadiusDefault;
        this.migRadius = migRadiusDefault;
        this.passWave = KeyCode.P;
        this.increaseHp = KeyCode.H;
        this.randomTank = KeyCode.T;
        this.isMute = false;
        this.difficulty = "Easy";
    }

    public void setRightKeyCode(KeyCode rightKeyCode) {
        this.rightKeyCode = rightKeyCode;
    }

    public void setLeftKeyCode(KeyCode leftKeyCode) {
        this.leftKeyCode = leftKeyCode;
    }

    public void setUpKeyCode(KeyCode upKeyCode) {
        this.upKeyCode = upKeyCode;
    }

    public void setDownKeyCode(KeyCode downKeyCode) {
        this.downKeyCode = downKeyCode;
    }

    public void setShootingBomb(KeyCode shootingBomb) {
        this.shootingBomb = shootingBomb;
    }

    public void setShootingRadioActive(KeyCode shootingRadioActive) {
        this.shootingRadioActive = shootingRadioActive;
    }

    public void setShootingCluster(KeyCode shootingCluster) {
        this.shootingCluster = shootingCluster;
    }

    public void setFreezeMap(KeyCode freezeMap) {
        this.freezeMap = freezeMap;
    }

    public void setEarningCluster(KeyCode earningCluster) {
        this.earningCluster = earningCluster;
    }

    public void setEarningRadioActiveBomb(KeyCode earningRadioActiveBomb) {
        this.earningRadioActiveBomb = earningRadioActiveBomb;
    }

    public void setPassWave(KeyCode passWave) {
        this.passWave = passWave;
    }

    public void setIncreaseHp(KeyCode increaseHp) {
        this.increaseHp = increaseHp;
    }

    public void setRandomTank(KeyCode randomTank) {
        this.randomTank = randomTank;
    }

    public String getBlackAndWhite() {
        if (isBlackAndWhite) {
            return "Black and White";
        } else {
            return "Regular";
        }
    }
    public String getMute() {
        if (isMute) {
            return "Mute";
        } else {
            return "Unmute";
        }
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
        if (difficulty.equals("Easy")) {
            this.speed = speedDefault;
            this.tankRadius = tankRadiusDefault;
            this.migRadius = migRadiusDefault;
        } else if (difficulty.equals("Medium")) {
            this.speed = 2 * speedDefault;
            this.tankRadius = 2 * tankRadiusDefault;
            this.migRadius = 2 * migRadiusDefault;
        } else if (difficulty.equals("Hard")) {
            this.speed = 3 * speedDefault;
            this.tankRadius = 3 * tankRadiusDefault;
            this.migRadius = 3 * migRadiusDefault;
        }
    }

    public boolean isBlackAndWhite() {
        return isBlackAndWhite;
    }

    public boolean isMute() {
        return isMute;
    }

    public double getMigRadius() {
        return migRadius;
    }

    public double getTankRadius() {
        return tankRadius;
    }

    public double getSpeed() {
        return speed;
    }

    public KeyCode getEarningCluster() {
        return earningCluster;
    }

    public KeyCode getEarningRadioActiveBomb() {
        return earningRadioActiveBomb;
    }

    public KeyCode getFreezeMap() {
        return freezeMap;
    }

    public KeyCode getShootingCluster() {
        return shootingCluster;
    }

    public KeyCode getShootingRadioActive() {
        return shootingRadioActive;
    }

    public KeyCode getShootingBomb() {
        return shootingBomb;
    }

    public KeyCode getRightKeyCode() {
        return rightKeyCode;
    }

    public KeyCode getLeftKeyCode() {
        return leftKeyCode;
    }

    public KeyCode getUpKeyCode() {
        return upKeyCode;
    }

    public KeyCode getDownKeyCode() {
        return downKeyCode;
    }

    public void setMute(String newValue) {
        if (newValue.equals("Mute")) {
            this.isMute = true;
        } else {
            this.isMute = false;
        }
    }
    public void setBlackAndWhite(String newValue) {
        if (newValue.equals("Regular")) {
            this.isBlackAndWhite = false;
        } else {
            this.isBlackAndWhite = true;
        }
    }

    public KeyCode getPassWave() {
        return this.passWave;
    }

    public KeyCode getIncreaseHp() {
        return this.increaseHp;
    }

    public KeyCode getRandomTank() {
        return this.randomTank;
    }
}

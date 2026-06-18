package model;

import javafx.scene.image.Image;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
import java.util.Random;
import java.util.Set;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private boolean isGuest;
    private String username;
    private String password;
    private transient Image avatarImage;
    private transient Game currentGame;
    private int shoots;
    private int kills;
    private Setting setting;
    private int score;
    private int lastWaveNumber;
    private int killsProductDifficulty;
    private String avatarImagePath;


    public User(String username, String password, boolean isGuest) {
        this.isGuest = isGuest;
        this.kills = 0;
        this.shoots = 0;
        this.lastWaveNumber = 1;
        this.killsProductDifficulty = 0;
        this.score = 0;
        this.username = username;
        this.password = password;
        this.avatarImage = generateRandomAvatar();
        this.setting = new Setting();
    }

    public int getShoots() {
        return shoots;
    }

    public int getKills() {
        return kills;
    }

    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject();
        oos.writeObject(avatarImagePath);
    }

    private void readObject(ObjectInputStream ois) throws ClassNotFoundException, IOException {
        ois.defaultReadObject();
        avatarImagePath = (String) ois.readObject();
        if (avatarImagePath != null) {
            this.avatarImage = new Image(avatarImagePath);
        } else {
            this.avatarImage = generateRandomAvatar();
        }
    }

    public void increaseKillsProductDifficulty(int number) {
        killsProductDifficulty += number;
    }

    public int getKillsProductDifficulty() {
        return killsProductDifficulty;
    }

    public int getLastWaveNumber() {
        return lastWaveNumber;
    }

    public void setLastWaveNumber(int lastWaveNumber) {
        this.lastWaveNumber = lastWaveNumber;
    }

    public void increaseScore(int score) {
        this.score += score;
    }

    public int getScore() {
        return score;
    }

    public Setting getSetting() {
        return setting;
    }

    public boolean isGuest() {
        return isGuest;
    }

    public void increaseShoots() {
        this.shoots++;
    }

    public void increaseKills() {
        this.kills++;
    }

    public Game getCurrentGame() {
        return currentGame;
    }

    public void setCurrentGame(Game currentGame) {
        this.currentGame = currentGame;
    }

    private Image generateRandomAvatar() {
        Random generator = new Random();
        int randomNumber = generator.nextInt();
        if (randomNumber < 0) {
            randomNumber *= -1;
        }
        String address = "/Images/Avatars/" + ((randomNumber % 5) + 1) + ".png";
        Image avatarImage = new Image(User.class.getResource(address).toExternalForm());
        return avatarImage;
    }

    public Image getAvatarImage() {
        return avatarImage;
    }

    public void setAvatarImage(Image avatarImage) {
        this.avatarImage = avatarImage;
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

package model;

public class UserScore {
    private String username;
    private int score;
    private int waveNumber;
    private int kills;
    private int difficultyProduct;
    private int shoots;

    public UserScore(String username, int score, int waveNumber, int kills, int difficultyProduct, int shoots) {
        this.username = username;
        this.score = score;
        this.waveNumber = waveNumber;
        this.kills = kills;
        this.shoots = shoots;
        this.difficultyProduct = difficultyProduct;
    }

    public String getUsername() {
        return username;
    }

    public int getScore() {
        return score;
    }

    public int getWaveNumber() {
        return waveNumber;
    }

    public int getKills() {
        return kills;
    }

    public int getDifficultyProduct() {
        return difficultyProduct;
    }
    public double getAccuracy() {
        if (shoots != 0) {
            return (((double) kills)/ shoots) * 100;
        } else {
            return 0;
        }
    }
}

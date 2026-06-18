package view.animations;

import javafx.animation.AnimationTimer;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import model.*;
import model.components.*;

public class ShootingBomb extends AnimationTimer {
    private Game game;
    private Bomb bomb;
    private long startTime;
    private double vSpeed;
    private double hSpeed;
    private double theta;
    private double gravity;
    private double angleSign;
    private long pauseTime = 0;
    private long totalPauseDuration = 0;

    public ShootingBomb(Game game, Bomb bomb) {
        this.game = game;
        this.bomb = bomb;
        this.startTime = -1;
        this.hSpeed = game.getPlane().isFlipped() ? -230 : 230;
        this.vSpeed = 450;
        this.theta = 30;
        this.gravity = 3;
        this.angleSign = game.getPlane().isFlipped() ? 1 : -1;
        if (game.getPlane().isFlipped()) {
            bomb.setScaleX(-1);
        }
    }

    @Override
    public void handle(long l) {

        if (startTime == -1) startTime = l;
        double t = (l - startTime) / 1e9;

        double radians = Math.toRadians(theta);
        double x = hSpeed * Math.cos(radians) * t;
        double y = vSpeed * Math.sin(radians) * t - 0.5 * gravity * t * t;

        bomb.setTranslateX(x);
        bomb.setTranslateY(y);
        double angle = Math.toDegrees(Math.atan((Math.sin(radians) - gravity * t) / Math.cos(radians)));
        bomb.setRotate(angle * angleSign);
        for (Component gameObject : game.getComponents()) {
            if (bomb.getBoundsInParent().intersects(gameObject.getBoundsInParent())) {
                handleCollision(bomb, gameObject);
                break;
            }
        }
        if (bomb.getTranslateY() + bomb.getY() + 4 >= game.getHill().getYByX(bomb.getTranslateX() + bomb.getX())) {
            BlastAnimation blastAnimation = new BlastAnimation(bomb.getTranslateX() + bomb.getX(), bomb.getTranslateY() + bomb.getY() - 30, game);
            game.addNewBlastAnimation(blastAnimation);
            blastAnimation.run();
            game.removeAnimation(this);
            this.stop();
            game.getPane().getChildren().remove(bomb);
            game.setBombInGame(false);
            if (!game.getSetting().isMute()) {
                Media media = new Media(getClass().getResource("/Media/missileMiss.mp3").toString());
                MediaPlayer mediaPlayer = new MediaPlayer(media);
                game.addNewMediaPlayer(mediaPlayer);
                mediaPlayer.play();
                mediaPlayer.setOnEndOfMedia(() -> {
                    game.removeMediaPlayer(mediaPlayer);
                });
            }
        }
        if (bomb.getX() + bomb.getTranslateX() >= Size.GAME_WIDTH.getSize() || bomb.getX() + bomb.getTranslateX() <= -15 || bomb.getY() + bomb.getTranslateY() >= Size.GAME_HEIGHT.getSize() + 15) {
            game.setBombInGame(false);
            game.removeAnimation(this);
            this.stop();
        }
    }

    public void pause() {
        pauseTime = System.nanoTime();
        this.stop();
    }

    public void resume() {
        totalPauseDuration += System.nanoTime() - pauseTime;
        long resumeTime = System.nanoTime();
        totalPauseDuration += resumeTime - pauseTime;
        startTime += resumeTime - pauseTime;
        pauseTime = 0;
        this.start();
    }

    private void handleCollision(Bomb bomb, Component gameObject) {
        FireAnimation fireAnimation = new FireAnimation(gameObject.getX() + gameObject.getWIDTH() / 2, gameObject.getY() + gameObject.getHEIGHT() - 15, game);
        game.addNewFireAnimation(fireAnimation);
        fireAnimation.run();

        game.setBombInGame(false);
        game.getPane().getChildren().removeAll(bomb, gameObject);
        if (gameObject instanceof MovableComponents) {
            game.removeAnimation(((MovableComponents) gameObject).getRunAnimation());
            ((MovableComponents) gameObject).getRunAnimation().stop();
            if (gameObject instanceof ShooterTank) {
                game.getPane().getChildren().remove(((ShooterTank) gameObject).getCircle());
            }
        } else if (gameObject instanceof Building) {
            Bonus bonus = new Bonus(true, game, gameObject.getX() + 5, gameObject.getY() - 5);
            game.addBonus(bonus);
            bonus.runAnimation();
        } else if (gameObject instanceof Bunker) {
            Bonus bonus = new Bonus(false, game, gameObject.getX() + 5, gameObject.getY() - 5);
            game.addBonus(bonus);
            bonus.runAnimation();
        }
        if (!game.getSetting().isMute()) {
            Media media = new Media(getClass().getResource("/Media/missileHits.wav").toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            game.addNewMediaPlayer(mediaPlayer);
            mediaPlayer.play();
            mediaPlayer.setOnEndOfMedia(() -> {
                game.removeMediaPlayer(mediaPlayer);
            });
        }
        game.removeComponent(gameObject);
        game.removeAnimation(this);
        this.stop();
        if (!(gameObject instanceof Tree)) {
            game.increaseKills();
            game.updateKillsProductDifficulty();
            App.getLoggedInUser().increaseKills();
            if (gameObject instanceof ShooterTank) {
                App.getLoggedInUser().increaseScore(3);
            } else {
                App.getLoggedInUser().increaseScore(2);
            }
        } else {
            App.getLoggedInUser().increaseScore(1);
        }
        game.increaseIceAbility();
        if (game.getComponents().isEmpty()) {
            game.generateNextWave();
        }
    }
}
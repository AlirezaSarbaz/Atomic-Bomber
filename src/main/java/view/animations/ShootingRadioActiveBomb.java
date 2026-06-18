package view.animations;

import javafx.animation.AnimationTimer;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import model.*;
import model.components.*;

import java.util.Iterator;

public class ShootingRadioActiveBomb extends AnimationTimer {
    private Game game;
    private RadioActiveBomb radioActiveBomb;
    private long startTime;
    private double vSpeed;
    private double hSpeed;
    private double theta;
    private double gravity;
    private double angleSign;
    private long pauseTime = 0;
    private long totalPauseDuration = 0;

    public ShootingRadioActiveBomb(Game game, RadioActiveBomb radioActiveBomb) {
        this.game = game;
        this.radioActiveBomb = radioActiveBomb;
        this.startTime = -1;
        this.hSpeed = game.getPlane().isFlipped() ? -200 : 200;
        this.vSpeed = 600;
        this.theta = 20;
        this.gravity = 3;
        this.angleSign = game.getPlane().isFlipped() ? 1 : -1;
        if (game.getPlane().isFlipped()) {
            radioActiveBomb.setScaleX(-1);
        }
    }

    @Override
    public void handle(long l) {

        if (startTime == -1) startTime = l;
        double t = (l - startTime) / 1e9;

        double radians = Math.toRadians(theta);
        double x = hSpeed * Math.cos(radians) * t;
        double y = vSpeed * Math.sin(radians) * t - 0.5 * gravity * t * t;

        radioActiveBomb.setTranslateX(x);
        radioActiveBomb.setTranslateY(y);
        double angle = Math.toDegrees(Math.atan((Math.sin(radians) - gravity * t) / Math.cos(radians)));
        radioActiveBomb.setRotate(angle * angleSign);
        for (Component gameObject : game.getComponents()) {
            if (radioActiveBomb.getBoundsInParent().intersects(gameObject.getBoundsInParent())) {
                handleCollision(radioActiveBomb);
                break;
            }
        }

        if (radioActiveBomb.getTranslateY() + radioActiveBomb.getY() + 4 >= game.getHill().getYByX(radioActiveBomb.getTranslateX() + radioActiveBomb.getX())) {
            handleCollision(radioActiveBomb);
        }

        if (radioActiveBomb.getX() + radioActiveBomb.getTranslateX() >= Size.GAME_WIDTH.getSize() || radioActiveBomb.getX() + radioActiveBomb.getTranslateX() <= -15 || radioActiveBomb.getY() + radioActiveBomb.getTranslateY() >= Size.GAME_HEIGHT.getSize() + 15) {
            game.getPane().getChildren().remove(radioActiveBomb);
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

    private void handleCollision(RadioActiveBomb radioActiveBomb) {
        double x = radioActiveBomb.getX() + radioActiveBomb.getTranslateX();

        RadioActiveAnimation radioActiveAnimation =  new RadioActiveAnimation(x, game.getHill().getYByX(x) - 180, game);
        game.addRadioActiveAnimation(radioActiveAnimation);
        radioActiveAnimation.run();

        Iterator<Component> iterator = game.getComponents().iterator();
        while (iterator.hasNext()) {
            Component gameObject = iterator.next();
            if ((Math.abs(x - gameObject.getX()) <= 250) && game.getPane().getChildren().contains(gameObject)) {
                FireAnimation fireAnimation = new FireAnimation(gameObject.getX() + gameObject.getWIDTH() / 2, gameObject.getY() + gameObject.getHEIGHT() - 15, game);
                game.addNewFireAnimation(fireAnimation);
                fireAnimation.run();

                if (gameObject instanceof MovableComponents) {
                    game.removeAnimation(((MovableComponents) gameObject).getRunAnimation());
                    ((MovableComponents) gameObject).getRunAnimation().stop();
                   if (gameObject instanceof ShooterTank) {
                       game.getPane().getChildren().remove(((ShooterTank) gameObject).getCircle());
                   }
                }
                game.getPane().getChildren().remove(gameObject);
                iterator.remove();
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
            }
        }
        if (!game.getSetting().isMute()) {
            Media media = new Media(getClass().getResource("/Media/atomicHits.mp3").toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            game.addNewMediaPlayer(mediaPlayer);
            mediaPlayer.play();
            mediaPlayer.setOnEndOfMedia(() -> {
                game.removeMediaPlayer(mediaPlayer);
            });
        }
        game.getPane().getChildren().remove(radioActiveBomb);
        this.stop();
        game.removeAnimation(this);
        if (game.getComponents().isEmpty()) {
            game.generateNextWave();
        }
    }
}

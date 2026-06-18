package view.animations;

import javafx.animation.AnimationTimer;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import model.App;
import model.Bomblet;
import model.Game;
import model.Size;
import model.components.Component;
import model.components.MovableComponents;
import model.components.ShooterTank;
import model.components.Tree;

public class BombletAnimation extends AnimationTimer {
    private Game game;
    private Bomblet bomblet;
    private long startTime;
    private double vSpeed;
    private double hSpeed;
    private double theta;
    private double gravity;
    private double angleSign;
    private long pauseTime = 0;
    private long totalPauseDuration = 0;

    public BombletAnimation(Game game, Bomblet bomblet, double theta) {
        this.game = game;
        this.bomblet = bomblet;
        this.startTime = -1;
        this.hSpeed = theta < 0 ? -600 : 600;
        this.vSpeed = 150;
        this.theta = theta;
        this.gravity = 1;
        this.angleSign = game.getPlane().isFlipped() ? 1 : -1;
    }

    @Override
    public void handle(long l) {

        if (startTime == -1) startTime = l;
        double t = (l - startTime) / 1e9;

        double radians = Math.toRadians(theta);
        double x = hSpeed * Math.cos(radians) * t;
        double y = vSpeed * Math.sin(radians) * t - 0.5 * gravity * t * t;
        double angle = Math.toDegrees(Math.atan((Math.sin(radians) - gravity * t) / Math.cos(radians)));
        bomblet.setRotate(angle * angleSign);
        for (Component gameObject : game.getComponents()) {
            if (bomblet.getBoundsInParent().intersects(gameObject.getBoundsInParent())) {
                handleCollision(bomblet, gameObject);
                break;
            }
        }
        if (bomblet.getTranslateY() + bomblet.getY() + 4 >= game.getHill().getYByX(bomblet.getTranslateX() + bomblet.getX())) {
            this.stop();
            game.removeAnimation(this);
            BlastAnimation blastAnimation = new BlastAnimation(bomblet.getTranslateX() + bomblet.getX(), bomblet.getTranslateY() + bomblet.getY() - 30, game);
            game.addNewBlastAnimation(blastAnimation);
            blastAnimation.run();
            game.getPane().getChildren().remove(bomblet);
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
        bomblet.setTranslateX(x);
        bomblet.setTranslateY(y);
        if (bomblet.getX() + bomblet.getTranslateX() >= Size.GAME_WIDTH.getSize() || bomblet.getX() + bomblet.getTranslateX() <= -15 || bomblet.getY() + bomblet.getTranslateY() >= Size.GAME_HEIGHT.getSize() + 15) {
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

    private void handleCollision(Bomblet bomblet, Component gameObject) {
        FireAnimation fireAnimation = new FireAnimation(gameObject.getX() + gameObject.getWIDTH() / 2, gameObject.getY() + gameObject.getHEIGHT() - 15, game);
        game.addNewFireAnimation(fireAnimation);
        fireAnimation.run();
        game.getPane().getChildren().removeAll(bomblet, gameObject);
        if (gameObject instanceof MovableComponents) {
            game.removeAnimation(((MovableComponents) gameObject).getRunAnimation());
            ((MovableComponents) gameObject).getRunAnimation().stop();
            if (gameObject instanceof ShooterTank) {
                game.getPane().getChildren().remove(((ShooterTank) gameObject).getCircle());
            }
        }
        game.removeComponent(gameObject);
        game.removeAnimation(this);
        this.stop();
        if (!game.getSetting().isMute()) {
            Media media = new Media(getClass().getResource("/Media/bombletHits.mp3").toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            game.addNewMediaPlayer(mediaPlayer);
            mediaPlayer.play();
            mediaPlayer.setOnEndOfMedia(() -> {
                game.removeMediaPlayer(mediaPlayer);
            });
        }
        if (!(gameObject instanceof Tree)) {
            game.increaseKills();
            App.getLoggedInUser().increaseKills();
            game.updateKillsProductDifficulty();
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

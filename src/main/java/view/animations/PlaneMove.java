package view.animations;

import javafx.animation.*;
import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;
import model.*;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;

public class PlaneMove extends Transition implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient Pane pane;
    private Game game;
    private transient Plane plane;
    private double vSpeed;
    private double hSpeed;
    private final double totalSpeed = 1;
    private final int duration = 100;

    public PlaneMove(Game game) {
        this.game = game;
        this.pane = game.getPane();
        this.plane = game.getPlane();
        this.setCycleCount(-1);
        this.setCycleDuration(Duration.millis(duration));
    }

    @Override
    protected void interpolate(double v) {
        double angle = Math.toRadians(plane.getRotate());
        hSpeed = Math.cos(angle) * totalSpeed;
        vSpeed = Math.sin(angle) * totalSpeed;

        double y = plane.getY() + vSpeed;
        double x = plane.getX() + hSpeed;

        Iterator<Bonus> iterator = game.getBonusesInGame().iterator();
        while (iterator.hasNext()) {
            Bonus bonus = iterator.next();
            if (plane.getBoundsInParent().intersects(bonus.getBoundsInParent())) {
                iterator.remove();
                Platform.runLater(() -> {
                    game.getPane().getChildren().remove(bonus);
                    game.removeTransition(bonus.getPathTransition());
                    game.removeBonus(bonus);
                    if (bonus.isRadioActive()) {
                        game.increaseNumberOfRadioActiveBombs();
                    } else {
                        game.increaseNumberOfClusters();
                    }
                });
            }
        }

        if (y + 4 >= game.getHill().getYByX(x)) {
            if (App.getLoggedInUser().getCurrentGame() != null && App.getLoggedInUser().getCurrentGame().getHp() != 1) {
                game.decreaseHP();
                BlastAnimation blastAnimation = new BlastAnimation(x, y - 30, game);
                game.addNewBlastAnimation(blastAnimation);
                blastAnimation.run();
                if (!game.getSetting().isMute()) {
                    Media media = new Media(getClass().getResource("/Media/fire2.mp4").toString());
                    MediaPlayer mediaPlayer = new MediaPlayer(media);
                    game.addNewMediaPlayer(mediaPlayer);
                    mediaPlayer.play();
                    mediaPlayer.setOnEndOfMedia(() -> {
                        game.removeMediaPlayer(mediaPlayer);
                    });
                }
                PauseTransition pause = new PauseTransition(Duration.seconds(1.5));
                pause.setOnFinished(event -> {
                    this.play();
                    plane.setVisible(true);
                });
                this.pause();
                plane.setVisible(false);
                pause.play();
                game.addNewTransition(pause);
                x = 30;
                y = 250;
            } else if (App.getLoggedInUser().getCurrentGame() != null && App.getLoggedInUser().getCurrentGame().getHp() == 1) {
                game.endGame();
            }
        }

        if (x >= Size.GAME_WIDTH.getSize()) {
            x = 0;
            y = Math.min(y + vSpeed, game.getHill().getYByX(0) - 100);
        } else if (x + 55 <= 0) {
            x = Size.GAME_WIDTH.getSize();
            y = Math.min(y + vSpeed, game.getHill().getYByX(1138) - 100);
        }
        if (y <= 5) {
            RotateTransition rotateTransition = new RotateTransition(Duration.millis(0.1), plane);
            this.stop();
            this.setDelay(Duration.millis(5));
            this.play();
            if (!plane.isFlipped()) {
                rotateTransition.setByAngle(5);
                rotateTransition.play();
            } else if (plane.isFlipped()) {
                rotateTransition.setByAngle(-5);
                rotateTransition.play();
            }
        }
        plane.setX(x);
        plane.setY(y);
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        this.pane = game.getPane();
        this.plane = game.getPlane();
    }
}

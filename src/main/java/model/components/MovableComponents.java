package model.components;

import javafx.animation.*;
import javafx.util.Duration;
import model.App;
import model.Game;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class MovableComponents extends Component {
    private boolean isFlip;
    private double timeOfRun;
    private AnimationTimer runAnimation;
    private transient Game game;

    public MovableComponents(double WIDTH, double HEIGHT, boolean flip, double timeOfRun, AnimationTimer runAnimation, double x, Game game) {
        super(WIDTH, HEIGHT);
        this.isFlip = flip;
        this.timeOfRun = timeOfRun;
        this.runAnimation = runAnimation;
        this.game = game;
        if (flip) {
            this.setScaleX(-1);
        }
        Timeline pause = new Timeline(new KeyFrame(Duration.seconds(timeOfRun)));
        pause.setOnFinished(event -> {
            game.addNewAnimation(runAnimation);
            this.setX(x);
            this.setY(game.getHill().getYByX(x + this.getWIDTH() / 2) - this.getHEIGHT());
            this.setRotate(-Math.toDegrees(Math.atan((game.getHill().getYByX(x) - game.getHill().getYByX(x + 80)) / 80)));
            runAnimation.start();
            game.getPane().getChildren().add(this);
            if (this instanceof ShooterTank) {
                game.getPane().getChildren().add(((ShooterTank) this).getCircle());
            }
            game.removeTimeline(pause);
        });
        pause.play();
        pause.setCycleCount(1);
        game.addTimeline(pause);
    }
    public void setRunAnimation(AnimationTimer runAnimation) {
        this.runAnimation = runAnimation;
    }

    public AnimationTimer getRunAnimation() {
        return runAnimation;
    }

    public boolean isFlip() {
        return isFlip;
    }

    public void setFlip(boolean flip) {
        isFlip = flip;
    }
}

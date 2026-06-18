package model;

import javafx.animation.PathTransition;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.CubicCurveTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Bonus extends Rectangle {
    private transient PathTransition pathTransition;
    private boolean isRadioActive;
    private transient Game game;
    private double x;
    private double y;

    public Bonus(boolean isRadioActive, Game game, double x, double y) {
        super(40,40);
        this.isRadioActive = isRadioActive;
        this.x = x;
        this.y = y;
        this.game = game;
        if (isRadioActive) {
            this.setFill(new ImagePattern(new Image(Plane.class.getResource("/Images/bonusRadioActive.png").toExternalForm())));
        } else {
            this.setFill(new ImagePattern(new Image(Plane.class.getResource("/Images/bonusCluster.png").toExternalForm())));
        }
        this.setX(x);
        this.setY(y);
        game.getPane().getChildren().add(this);
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public PathTransition getPathTransition() {
        return pathTransition;
    }

    public boolean isRadioActive() {
        return isRadioActive;
    }

    public void runAnimation() {
        Path path = new Path();
        path.getElements().add(new MoveTo(x, y));

        CubicCurveTo cubicCurveTo = new CubicCurveTo(x + 70, y - 70, x - 90, y - 100, x, -50);
        path.getElements().add(cubicCurveTo);

        path.setStroke(Color.TRANSPARENT);

        pathTransition = new PathTransition();

        game.addNewTransition(pathTransition);

        pathTransition.setDuration(Duration.seconds(7));
        pathTransition.setPath(path);
        pathTransition.setNode(this);
        pathTransition.setCycleCount(1);
        pathTransition.setAutoReverse(false);

        pathTransition.setOnFinished(actionEvent -> {
            game.removeBonus(this);
            game.removeTransition(pathTransition);
        });

        pathTransition.play();
        game.getPane().getChildren().add(path);
    }
}
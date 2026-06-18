package model.components;

import javafx.animation.AnimationTimer;
import javafx.animation.Transition;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import model.App;
import model.Game;
import model.Plane;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class ShooterTank extends MovableComponents {
    private transient Circle circle;
    public ShooterTank(boolean flip, double timeOfRun, AnimationTimer runAnimation, double x, Game game) {
        super(64, 34, flip, timeOfRun, runAnimation, x, game);
        this.circle = new Circle(x + 32, game.getHill().getYByX(x) - 17, game.getSetting().getTankRadius());
        circle.setFill(null);
        circle.setStroke(Color.BLACK);
        circle.getStrokeDashArray().addAll(10.0, 10.0);
        setFill(new ImagePattern(new Image(Plane.class.getResource("/Images/shooterTank.png").toExternalForm())));
    }

    public Circle getCircle() {
        return circle;
    }
}

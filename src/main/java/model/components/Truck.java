package model.components;

import javafx.animation.AnimationTimer;
import javafx.animation.Transition;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import model.Game;
import model.Plane;

public class Truck extends MovableComponents {
    public Truck(boolean flip, double timeOfRun, AnimationTimer runAnimation, double x, Game game) {
        super(72, 34, flip, timeOfRun, runAnimation, x, game);
        setFill(new ImagePattern(new Image(Plane.class.getResource("/Images/truck.png").toExternalForm())));
    }
}

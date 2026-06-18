package model.components;

import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import model.Game;
import model.Plane;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class RegularTank extends MovableComponents {
    private Image image;


    public RegularTank(boolean flip, double timeOfRun, AnimationTimer runAnimation, double x, Game game) {
        super(72, 32, flip, timeOfRun, runAnimation, x, game);
        this.image = new Image(Plane.class.getResource("/Images/regularTank.png").toExternalForm());
        setFill(new ImagePattern(image));
    }

}

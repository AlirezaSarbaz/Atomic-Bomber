package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.animations.PlaneMove;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Plane extends Rectangle {
    private boolean flipped;
    private PlaneMove planeMove;
    public Plane() {
        super(55, 18);
        setX(30);
        setY(250);
        setFill(new ImagePattern(new Image(Plane.class.getResource("/Images/plane.png").toExternalForm())));
        this.flipped = false;
    }

    public PlaneMove getPlaneMove() {
        return planeMove;
    }

    public void setPlaneMove(PlaneMove planeMove) {
        this.planeMove = planeMove;
    }

    public boolean isFlipped() {
        return flipped;
    }

    public void setFlipped(boolean vFlipped) {
        this.flipped = vFlipped;
    }

}

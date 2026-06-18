package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class Cluster extends Rectangle {
    private Game game;

    public Cluster(Game game) {
        super(22, 10);
        this.game = game;
        this.setX(game.getPlane().getX() + 20);
        this.setY(game.getPlane().getY() + 5);
        this.setFill(new ImagePattern(new Image(Plane.class.getResource("/Images/cluster/clusterBomb.png").toExternalForm())));
    }
}

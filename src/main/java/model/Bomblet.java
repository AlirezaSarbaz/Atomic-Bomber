package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class Bomblet extends Rectangle {
    private Game game;
    private Cluster cluster;

    public Bomblet(Game game, Cluster cluster,double x, double y) {
        super(5, 3);
        this.game = game;
        this.cluster = cluster;
        this.setX(x);
        this.setY(y);
        this.setFill(new ImagePattern(new Image(Plane.class.getResource("/Images/cluster/bomblet.png").toExternalForm())));
        game.getPane().getChildren().add(this);
    }
}

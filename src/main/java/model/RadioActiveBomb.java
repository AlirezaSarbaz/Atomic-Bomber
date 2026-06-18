package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.SignUpMenu;

public class RadioActiveBomb extends Rectangle {
    private Game game;

    public RadioActiveBomb(Game game) {
        super(14, 7);
        this.game = game;
        this.setX(game.getPlane().getX() + 20);
        this.setY(game.getPlane().getY() + 5);
        this.setFill(new ImagePattern(new Image(Plane.class.getResource("/Images/radioActiveBomb.png").toExternalForm())));
    }
}

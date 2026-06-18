package model.components;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import model.Game;


public class Building extends Component {
    private Hill hill;
    private Game game;

    public Building(Game game, double x) {
        super(96, 80);
        this.hill = game.getHill();
        this.game = game;
        setFill(new ImagePattern(new Image(Building.class.getResource("/Images/building.png").toExternalForm())));
        this.setRotate(-Math.toDegrees(Math.atan((hill.getYByX(x) - hill.getYByX(x + 80)) / 80)));
        this.setX(x);
        this.setY(hill.getYByX(x + this.getWIDTH() / 2) - this.getHEIGHT() + 5);
        game.getPane().getChildren().add(this);
    }
}

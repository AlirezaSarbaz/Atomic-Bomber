package model.components;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import model.Game;
import model.Plane;

public class Bunker extends Component{
    private Hill hill;
    private Game game;
    public Bunker(Game game,double x) {
        super(96, 80);
        this.hill = game.getHill();
        this.game = game;
        setFill(new ImagePattern(new Image(Plane.class.getResource("/Images/bunker.png").toExternalForm())));
        this.setRotate(-Math.toDegrees(Math.atan((hill.getYByX(x) - hill.getYByX(x + 80)) / 80)));
        this.setX(x);
        this.setY(hill.getYByX(x + this.getWIDTH() / 2) - this.getHEIGHT() + 5);
        game.getPane().getChildren().add(this);
    }

}

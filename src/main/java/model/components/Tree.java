package model.components;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import model.Game;
import model.Plane;

public class Tree extends Component {
    private Hill hill;
    public Tree(Game game, int treeNumber, double x) {
        super(42, 70);
        this.hill = game.getHill();
        switch (treeNumber) {
            case 1:
                setFill(new ImagePattern(new Image(Plane.class.getResource("/Images/tree1.png").toExternalForm())));
                break;
            case 2:
                setFill(new ImagePattern(new Image(Plane.class.getResource("/Images/tree2.png").toExternalForm())));
                break;
            case 3:
                setFill(new ImagePattern(new Image(Plane.class.getResource("/Images/tree3.png").toExternalForm())));
                break;
        }
        this.setX(x);
        this.setY(hill.getYByX(x + this.getWIDTH() / 2) - this.getHEIGHT());
        this.setRotate(-Math.toDegrees(Math.atan((hill.getYByX(x) - hill.getYByX(x + 80)) / 80)));
        game.getPane().getChildren().add(this);
    }
}

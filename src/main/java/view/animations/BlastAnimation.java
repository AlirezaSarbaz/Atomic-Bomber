package view.animations;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import model.App;
import model.Game;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class BlastAnimation implements Serializable {
    private static final long serialVersionUID = 1L;
    private double x;
    private double y;
    private transient Pane pane;
    private Game game;
    private transient Timeline timeline;

    public BlastAnimation(double x, double y, Game game) {
        this.x = x;
        this.y = y;
        this.game = game;
        this.pane = game.getPane();
    }

    public void run() {
        Image image1 = new Image(PlaneMove.class.getResource("/Images/bigBlast1.png").toExternalForm());
        Image image2 = new Image(PlaneMove.class.getResource("/Images/bigBlast2.png").toExternalForm());
        Image image3 = new Image(PlaneMove.class.getResource("/Images/bigBlast3.png").toExternalForm());
        Image image4 = new Image(PlaneMove.class.getResource("/Images/bigBlast4.png").toExternalForm());
        Image image5 = new Image(PlaneMove.class.getResource("/Images/blackSmoke.png").toExternalForm());

        ImageView imageView = new ImageView();
        ImageView imageView1 = new ImageView();
        ImageView imageView2 = new ImageView();
        imageView.setX(x);
        imageView.setY(y);
        imageView1.setX(x + 5);
        imageView1.setY(y - 5);
        imageView2.setX(x + 10);
        imageView2.setY(y - 10);
        imageView.setImage(image1);
        imageView1.setImage(image5);
        imageView2.setImage(image5);

        timeline = new Timeline(
                new KeyFrame(Duration.seconds(0.1), e -> imageView.setImage(image1)),
                new KeyFrame(Duration.seconds(0.1), e -> imageView.setImage(image2)),
                new KeyFrame(Duration.seconds(0.2), e -> imageView.setImage(image3)),
                new KeyFrame(Duration.seconds(0.3), e -> imageView.setImage(image4)),
                new KeyFrame(Duration.seconds(0.9), e -> imageView.setImage(null)),
                new KeyFrame(Duration.seconds(2), e -> imageView1.setImage(null)),
                new KeyFrame(Duration.seconds(3), e -> imageView2.setImage(null))
        );
        timeline.setOnFinished(actionEvent -> {
            game.removeTimeline(timeline);
            game.removeFireBlastAnimation(this);
        });

        timeline.setCycleCount(1);
        timeline.play();

        game.addTimeline(timeline);

        pane.getChildren().add(imageView);
        pane.getChildren().add(imageView1);
        pane.getChildren().add(imageView2);
    }

    public Timeline getTimeline() {
        return timeline;
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        this.pane = game.getPane();
        this.timeline = new Timeline();
    }
}

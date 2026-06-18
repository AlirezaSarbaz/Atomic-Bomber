package view.animations;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import model.Game;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class RadioActiveAnimation implements Serializable {
    private static final long serialVersionUID = 1L;
    private double x;
    private double y;
    private Game game;
    private transient Pane pane;
    private transient Timeline timeline;

    public RadioActiveAnimation(double x, double y, Game game) {
        this.x = x;
        this.y = y;
        this.game = game;
        this.pane = game.getPane();
    }

    public Timeline getTimeline() {
        return timeline;
    }

    public void run() {
        Image image1 = new Image(PlaneMove.class.getResource("/Images/nukeStem.png").toExternalForm());
        Image image2 = new Image(PlaneMove.class.getResource("/Images/nukeTop1.png").toExternalForm());
        Image image3 = new Image(PlaneMove.class.getResource("/Images/nukeTop2.png").toExternalForm());
        Image image4 = new Image(PlaneMove.class.getResource("/Images/nukeTop3.png").toExternalForm());
        ImageView imageView1 = new ImageView();
        ImageView imageView2 = new ImageView();
        imageView1.setX(x);
        imageView1.setY(y);
        imageView2.setX(x - 40);
        imageView2.setY(y - 80);

        imageView1.setImage(image1);
        imageView2.setImage(image2);
        imageView2.setFitWidth(184);
        imageView2.setFitHeight(128);

        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1.2), e -> imageView2.setImage(image3)),
                new KeyFrame(Duration.seconds(0.8), e -> imageView2.setImage(image4)),
                new KeyFrame(Duration.seconds(4), e -> {
                    imageView1.setImage(null);
                    imageView2.setImage(null);
                })
        );
        timeline.setOnFinished(actionEvent -> {
            game.removeTimeline(timeline);
            game.removeRadioActiveAnimation(this);
        });
        timeline.setCycleCount(1);
        timeline.play();

        game.addTimeline(timeline);

        pane.getChildren().add(imageView1);
        pane.getChildren().add(imageView2);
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

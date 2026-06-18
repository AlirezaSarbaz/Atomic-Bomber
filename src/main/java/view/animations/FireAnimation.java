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

public class FireAnimation implements Serializable {
    private static final long serialVersionUID = 1L;
    private double x;
    private double y;
    private transient Pane pane;
    private transient Game game;
    private transient Timeline timeline;
    public FireAnimation(double x, double y, Game game) {
        this.x = x;
        this.y = y;
        this.game = game;
        this.pane = game.getPane();
    }

    public void run() {
        Image image1 = new Image(PlaneMove.class.getResource("/Images/fire1.png").toExternalForm());
        Image image2 = new Image(PlaneMove.class.getResource("/Images/fire2.png").toExternalForm());
        Image image3 = new Image(PlaneMove.class.getResource("/Images/fire3.png").toExternalForm());
        Image image4 = new Image(PlaneMove.class.getResource("/Images/blackSmoke.png").toExternalForm());
        ImageView imageView1 = new ImageView();
        ImageView imageView2 = new ImageView();
        ImageView imageView3 = new ImageView();
        ImageView imageView4 = new ImageView();
        ImageView imageView5 = new ImageView();
        ImageView imageView6 = new ImageView();
        ImageView imageView7 = new ImageView();

        imageView1.setX(x);
        imageView1.setY(y);
        imageView2.setX(x + 5);
        imageView2.setY(y - 5);
        imageView3.setX(x + 10);
        imageView3.setY(y - 10);
        imageView4.setX(x + 15);
        imageView4.setY(y - 30);
        imageView5.setX(x - 10);
        imageView5.setY(y - 10);
        imageView6.setX(x - 10);
        imageView6.setY(y - 20);
        imageView7.setX(x);
        imageView7.setY(y - 10);
        imageView1.setImage(image1);
        imageView2.setImage(image2);
        imageView3.setImage(image3);
        imageView4.setImage(image4);
        imageView5.setImage(image4);
        imageView6.setImage(image4);
        imageView7.setImage(image4);
        timeline = new Timeline(
                new KeyFrame(Duration.seconds(0.1), e -> imageView1.setImage(image1)),
                new KeyFrame(Duration.seconds(0.1), e -> imageView1.setImage(image2)),
                new KeyFrame(Duration.seconds(0.2), e -> imageView1.setImage(image3)),
                new KeyFrame(Duration.seconds(0.3), e -> imageView2.setImage(null)),
                new KeyFrame(Duration.seconds(0.9), e -> imageView3.setImage(null)),
                new KeyFrame(Duration.seconds(2), e -> imageView4.setImage(null)),
                new KeyFrame(Duration.seconds(3), e -> imageView5.setImage(null)),
                new KeyFrame(Duration.seconds(2), e -> imageView6.setImage(null)),
                new KeyFrame(Duration.seconds(2), e -> imageView7.setImage(null)),
                new KeyFrame(Duration.seconds(1), e -> imageView1.setImage(null))
                );
        timeline.setOnFinished(actionEvent -> {
            game.removeTimeline(timeline);
            game.removeFireAnimation(this);
        });
        timeline.setCycleCount(1);
        timeline.play();

        game.addTimeline(timeline);

        pane.getChildren().add(imageView1);
        pane.getChildren().add(imageView2);
        pane.getChildren().add(imageView3);
        pane.getChildren().add(imageView4);
        pane.getChildren().add(imageView5);
        pane.getChildren().add(imageView6);
        pane.getChildren().add(imageView7);
    }
    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        this.pane = game.getPane();
        this.timeline = new Timeline();
    }

    public Timeline getTimeline() {
        return timeline;
    }
}

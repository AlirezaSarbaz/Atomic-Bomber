package model.components;

import javafx.animation.AnimationTimer;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import model.App;
import model.Game;
import model.Plane;
import view.animations.MigMove;

public class Mig extends Rectangle {
    private Circle circle;
    private double x;
    private MigMove runAnimation;
    private boolean isFlip;
    public Mig(boolean flip, double timeOfRun, MigMove runAnimation, double y, Game game, int duration) {
        this.setWidth(39);
        this.setHeight(13);
        this.isFlip = flip;
        this.runAnimation = runAnimation;
        if (flip) {
            this.setScaleX(-1);
            x = 1050;
        } else {
            x = 88;
        }
        this.circle = new Circle(x, y + 6.5, game.getSetting().getMigRadius());
        circle.setFill(null);
        circle.setStroke(Color.BLACK);
        circle.getStrokeDashArray().addAll(10.0, 10.0);
        Timeline showWarning = new Timeline(new KeyFrame(Duration.seconds(timeOfRun - 4)));
        game.addTimeline(showWarning);
        showWarning.play();
        showWarning.setOnFinished(actionEvent -> {
            game.removeTimeline(showWarning);
            ImageView imageView = new ImageView(new Image(Mig.class.getResource("/Images/migWarning.png").toExternalForm()));
            imageView.setLayoutX(150);
            imageView.setLayoutY(150);
            game.getPane().getChildren().add(imageView);
            Timeline removeWarning = new Timeline(new KeyFrame(Duration.seconds(4)));
            game.addTimeline(removeWarning);
            removeWarning.setOnFinished(actionEvent1 -> {
                game.removeTimeline(removeWarning);
                game.getPane().getChildren().remove(imageView);
            });
            removeWarning.play();
        });


        Timeline pause = new Timeline(new KeyFrame(Duration.seconds(timeOfRun)));
        pause.setOnFinished(event -> {
            setFill(new ImagePattern(new Image(Plane.class.getResource("/Images/mig.png").toExternalForm())));
            game.addNewAnimation(runAnimation);
            this.setX(x);
            this.setY(y);
            runAnimation.start();
            game.getPane().getChildren().addAll(this, circle);
            game.removeTimeline(pause);
            Timeline pause2 = new Timeline(new KeyFrame(Duration.seconds(duration)));
            pause2.setOnFinished(event2 -> {
                game.getPane().getChildren().removeAll(this, circle);
                runAnimation.stop();
                game.removeAnimation(runAnimation);
                game.removeTimeline(pause2);
            });
            pause2.play();
            pause2.setCycleCount(1);
            game.addTimeline(pause2);
        });
        pause.play();
        pause.setCycleCount(1);
        game.addTimeline(pause);
    }

    public boolean isFlip() {
        return isFlip;
    }

    public MigMove getRunAnimation() {
        return runAnimation;
    }

    public Circle getCircle() {
        return circle;
    }
}

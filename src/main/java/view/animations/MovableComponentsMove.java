package view.animations;

import javafx.animation.AnimationTimer;
import javafx.animation.PathTransition;
import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.util.Duration;
import model.App;
import model.Game;
import model.components.Hill;
import model.components.MovableComponents;
import model.components.ShooterTank;

import java.io.*;

public class MovableComponentsMove extends AnimationTimer implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient Pane pane;
    private transient Game game;
    private transient Hill hill;
    private MovableComponents movableComponents;
    private double totalSpeed;
    private int direction;
    private transient Circle circle;
    private boolean isBullet;

    public MovableComponentsMove(Game game) {
        this.game = game;
        this.pane = game.getPane();
        this.hill = game.getHill();
        this.totalSpeed = game.getSetting().getSpeed();
        this.isBullet = false;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public void setMovableComponents(MovableComponents movableComponents) {
        this.movableComponents = movableComponents;
        this.direction = movableComponents.isFlip() ? -1 : 1;
        if (movableComponents instanceof ShooterTank) {
            this.circle = ((ShooterTank) movableComponents).getCircle();
        }
    }


    @Override
    public void handle(long now) {
        double x = movableComponents.getX();
        double y = movableComponents.getY();
        double angle = 0;
        if (!movableComponents.isFlip()) {
            angle = Math.atan((hill.getYByX(x + 64) - hill.getYByX(x + 32)) / 32);
        } else {
            angle = Math.atan((hill.getYByX(x + 64) - hill.getYByX(x + 32)) / 32);
        }

        double hSpeed = direction * (Math.cos(angle) * totalSpeed);
        double vSpeed = direction * (Math.sin(angle) * totalSpeed);

        if (movableComponents.isFlip() && x <= 10) {
            direction *= -1;
            movableComponents.setFlip(false);
            movableComponents.setScaleX(1);
        } else if (!movableComponents.isFlip() && (x + 64) >= 1128) {
            direction *= -1;
            movableComponents.setFlip(true);
            movableComponents.setScaleX(-1);
        } else {
            movableComponents.setX(x + hSpeed);
            movableComponents.setY(y + vSpeed);
            movableComponents.setRotate(Math.toDegrees(angle));
            if (movableComponents instanceof ShooterTank) {
                circle.setCenterX(x + hSpeed + 32);
                circle.setCenterY(y + vSpeed + 17);
            }
        }
        if (movableComponents instanceof ShooterTank) {
            if (((ShooterTank) movableComponents).getCircle().intersects(game.getPlane().getBoundsInParent()) && !isBullet) {
                if (!game.getSetting().isMute()) {
                    Media media = new Media(getClass().getResource("/Media/shoot.mp4").toString());
                    MediaPlayer mediaPlayer = new MediaPlayer(media);
                    game.addNewMediaPlayer(mediaPlayer);
                    mediaPlayer.play();
                    mediaPlayer.setOnEndOfMedia(() -> {
                        game.removeMediaPlayer(mediaPlayer);
                    });
                }
                this.isBullet = true;
                ImageView imageView = new ImageView(MovableComponents.class.getResource("/Images/bullet.png").toExternalForm());

                double startX = circle.getCenterX();
                double startY = circle.getCenterY();
                double endX = 0;
                double endY = game.getPlane().getY();
                if (!game.getPlane().isFlipped()) {
                    endX = game.getPlane().getX() + 150;
                } else {
                    endX = game.getPlane().getX() - 95;
                }
                double angle1 = Math.toDegrees(Math.atan((endY - startY) / (endX - startX)));
                if (!game.getPlane().isFlipped()) {
                    imageView.setRotate(angle1);
                } else {
                    imageView.setRotate(-180 + angle1);
                }

                Path path = new Path();
                path.getElements().add(new MoveTo(startX, startY));
                path.getElements().add(new LineTo(endX, endY));

                path.setStroke(Color.TRANSPARENT);

                PathTransition pathTransition = new PathTransition();
                game.addNewTransition(pathTransition);

                pathTransition.setDuration(Duration.seconds(0.7));
                pathTransition.setPath(path);
                pathTransition.setNode(imageView);
                pathTransition.setCycleCount(1);
                pathTransition.setAutoReverse(false);
                pane.getChildren().addAll(path, imageView);

                pathTransition.setOnFinished(actionEvent -> {
                    game.removeTransition(pathTransition);
                    this.isBullet = false;
                    PauseTransition pause = new PauseTransition(Duration.seconds(2));
                    imageView.setImage(new Image(MovableComponents.class.getResource("/Images/cluster/smoke.png").toExternalForm()));
                    pause.play();
                    pause.setOnFinished(event -> (imageView).setVisible(false));
                    game.addNewTransition(pause);
                    pause.setOnFinished(actionEvent1 -> {
                        game.removeTransition(pause);
                        pane.getChildren().remove(imageView);
                    });
                });
                pathTransition.play();


                AnimationTimer collisionChecker = new AnimationTimer() {
                    private int flag = 0;
                    @Override
                    public void handle(long now) {
                        if (imageView.getBoundsInParent().intersects(game.getPlane().getBoundsInParent()) && (flag == 0)) {
                            flag++;
                            pane.getChildren().remove(imageView);
                            game.removeTransition(pathTransition);
                            if (App.getLoggedInUser().getCurrentGame().getHp() != 1) {

                                game.decreaseHP();
                                FireAnimation fireAnimation = new FireAnimation(game.getPlane().getX(), game.getPlane().getY(), game);
                                game.addNewFireAnimation(fireAnimation);
                                fireAnimation.run();

                                game.getPlane().getPlaneMove().stop();
                                game.getPlane().setX(30);
                                game.getPlane().setY(250);
                                PauseTransition pause = new PauseTransition(Duration.seconds(1.5));
                                pause.setOnFinished(event -> {
                                    game.getPlane().setVisible(true);
                                    game.removeTransition(pause);
                                    game.getPlane().getPlaneMove().play();
                                });
                                game.getPlane().setVisible(false);
                                pause.play();
                                game.addNewTransition(pause);
                                if (!game.getSetting().isMute()) {
                                    Media media = new Media(getClass().getResource("/Media/fire2.mp4").toString());
                                    MediaPlayer mediaPlayer = new MediaPlayer(media);
                                    game.addNewMediaPlayer(mediaPlayer);
                                    mediaPlayer.play();
                                    mediaPlayer.setOnEndOfMedia(() -> {
                                        game.removeMediaPlayer(mediaPlayer);
                                    });
                                }
                            } else if (App.getLoggedInUser().getCurrentGame().getHp() == 1) {
                                game.endGame();
                            }
                        }
                    }
                };
                collisionChecker.start();
            }
        }
    }

    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject();
    }

    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();
        this.pane = game.getPane();
        this.hill = game.getHill();
        if (movableComponents instanceof ShooterTank) {
            this.circle = ((ShooterTank) movableComponents).getCircle();
        }
    }
}











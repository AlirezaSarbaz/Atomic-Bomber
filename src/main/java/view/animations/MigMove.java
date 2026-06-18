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
import javafx.scene.shape.Circle;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.util.Duration;
import model.App;
import model.Game;
import model.components.Mig;
import model.components.MovableComponents;


public class MigMove extends AnimationTimer {
    private Pane pane;
    private Game game;
    private Mig mig;
    private double totalSpeed;
    private int direction;
    private Circle circle;
    private boolean isBullet;

    public MigMove(Game game) {
        this.game = game;
        this.pane = game.getPane();
        this.totalSpeed = game.getSetting().getSpeed();
        this.isBullet = false;
    }

    public void setMig(Mig mig) {
        this.mig = mig;
        this.direction = mig.isFlip() ? -1 : 1;
        this.circle = mig.getCircle();
    }

    @Override
    public void handle(long l) {
        double x = mig.getX();

        double hSpeed = direction * totalSpeed;

        if (mig.isFlip() && x <= -200) {
            mig.setX(1050);
        } else if (!mig.isFlip() && (x + 39) >= 1338) {
            mig.setX(88);
        } else {
            mig.setX(x + hSpeed);
            circle.setCenterX(x + hSpeed + 19.5);
        }
        if (mig.getCircle().intersects(game.getPlane().getBoundsInParent()) && !isBullet) {
            this.isBullet = true;
            if (!game.getSetting().isMute()) {
                Media media = new Media(getClass().getResource("/Media/shoot.mp4").toString());
                MediaPlayer mediaPlayer = new MediaPlayer(media);
                game.addNewMediaPlayer(mediaPlayer);
                mediaPlayer.play();
                mediaPlayer.setOnEndOfMedia(() -> {
                    game.removeMediaPlayer(mediaPlayer);
                });
            }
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
                PauseTransition pause = new PauseTransition(Duration.seconds(3));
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
                        this.stop();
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
                            if (!game.getSetting().isMute()) {
                                Media media = new Media(getClass().getResource("/Media/fire2.mp4").toString());
                                MediaPlayer mediaPlayer = new MediaPlayer(media);
                                game.addNewMediaPlayer(mediaPlayer);
                                mediaPlayer.play();
                                mediaPlayer.setOnEndOfMedia(() -> {
                                    game.removeMediaPlayer(mediaPlayer);
                                });
                            }
                            pause.play();
                            game.addNewTransition(pause);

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

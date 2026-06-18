package controller;

import javafx.animation.*;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;
import model.*;
import model.components.Component;
import model.components.Hill;
import model.components.ShooterTank;
import view.animations.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class GameController {

    public void moveRight(Game game) {
        Plane plane = game.getPlane();
        if (plane.isFlipped()) {
            RotateTransition rotateTransition = new RotateTransition(Duration.millis(400), plane);
            rotateTransition.setByAngle(180);
            rotateTransition.play();
            plane.setScaleY(1);
            plane.setFlipped(false);
        }
    }

    public void moveLeft(Game game) {
        Plane plane = game.getPlane();
        if (!plane.isFlipped()) {
            RotateTransition rotateTransition = new RotateTransition(Duration.millis(400), plane);
            rotateTransition.setByAngle(180);
            rotateTransition.play();
            plane.setScaleY(-1);
            plane.setFlipped(true);
        }
    }

    public void moveUp(Game game) {
        Plane plane = game.getPlane();
        int rotationAdjustment = -10;
        rotatePlane(plane, rotationAdjustment);
    }

    public void moveDown(Game game) {
        Plane plane = game.getPlane();
        int rotationAdjustment = 10;
        rotatePlane(plane, rotationAdjustment);
    }

    private void rotatePlane(Plane plane, double angle) {
        RotateTransition rotateTransition = new RotateTransition(Duration.millis(60), plane);
        rotateTransition.setByAngle(angle);
        rotateTransition.setOnFinished(event -> checkFlip(plane));
        rotateTransition.play();
    }

    private void checkFlip(Plane plane) {
        double currentRotation = plane.getRotate() % 360;
        if (Math.abs(currentRotation) > 90 && Math.abs(currentRotation) < 270) {
            if (!plane.isFlipped()) {
                plane.setScaleY(-1);
                plane.setFlipped(true);
            }
        } else if (Math.abs(currentRotation) < 90 || Math.abs(currentRotation) > 270) {
            if (plane.isFlipped()) {
                plane.setScaleY(1);
                plane.setFlipped(false);
            }
        }
    }

    public void shootingBomb(Game game) {
        if (!game.isBombInGame()) {
            Bomb bomb = new Bomb(game);
            int planeIndex = game.getPane().getChildren().indexOf(game.getPlane());
            game.getPane().getChildren().add(planeIndex, bomb);
            ShootingBomb shootingBomb = new ShootingBomb(game, bomb);
            game.addNewAnimation(shootingBomb);
            shootingBomb.start();
            game.setBombInGame(true);
            game.increaseShoots();
            App.getLoggedInUser().increaseShoots();
        }
    }

    public void shootingRadioActive(Game game) {
        if (game.getNumberOfRadioActiveBombs() != 0) {
            RadioActiveBomb radioActiveBomb = new RadioActiveBomb(game);
            int planeIndex = game.getPane().getChildren().indexOf(game.getPlane());
            game.getPane().getChildren().add(planeIndex, radioActiveBomb);
            ShootingRadioActiveBomb shootingRadioActiveBomb = new ShootingRadioActiveBomb(game, radioActiveBomb);
            game.addNewAnimation(shootingRadioActiveBomb);
            shootingRadioActiveBomb.start();
            game.decreaseNumberOfRadioActiveBombs();
            game.increaseShoots();
            App.getLoggedInUser().increaseShoots();
        }
    }

    public void shootingClusterBomb(Game game) {
        if (game.getNumberOfClusters() != 0) {
            Cluster cluster = new Cluster(game);
            int planeIndex = game.getPane().getChildren().indexOf(game.getPlane());
            game.getPane().getChildren().add(planeIndex, cluster);
            ShootingCluster shootingCluster = new ShootingCluster(game, cluster);
            game.addNewAnimation(shootingCluster);
            shootingCluster.start();
            game.decreaseNumberOfClusters();
            game.increaseShoots();
            App.getLoggedInUser().increaseShoots();
        }
    }

    public void earningRadioActive(Game game) {
        game.increaseNumberOfRadioActiveBombs();
    }

    public void earningCluster(Game game) {
        game.increaseNumberOfClusters();
    }

    public void pauseGame(Game game) {
        for (AnimationTimer animationTimer : game.getAnimationTimers()) {
            if (animationTimer instanceof ShootingBomb) {
                ((ShootingBomb) animationTimer).pause();
            } else if (animationTimer instanceof BombletAnimation) {
                ((BombletAnimation) animationTimer).pause();
            } else if (animationTimer instanceof ShootingRadioActiveBomb) {
                ((ShootingRadioActiveBomb) animationTimer).pause();
            } else if (animationTimer instanceof ShootingCluster) {
                ((ShootingCluster) animationTimer).pause();
            } else if (animationTimer instanceof ClusterFragmentAnimation) {
                ((ClusterFragmentAnimation) animationTimer).pause();
            } else {
                animationTimer.stop();
            }
        }
        for (Transition transition : game.getTransitions()) {
            transition.pause();
        }
        for (Timeline timeline : game.getTimelines()) {
            timeline.pause();
        }
        for (MediaPlayer mediaPlayer : game.getMediaPlayers()) {
            mediaPlayer.pause();
        }
    }

    public void resumeGame(Game game) {
        for (AnimationTimer animationTimer : game.getAnimationTimers()) {
            if (animationTimer instanceof ShootingBomb) {
                ((ShootingBomb) animationTimer).resume();
            } else if (animationTimer instanceof BombletAnimation) {
                ((BombletAnimation) animationTimer).resume();
            } else if (animationTimer instanceof ShootingRadioActiveBomb) {
                ((ShootingRadioActiveBomb) animationTimer).resume();
            } else if (animationTimer instanceof ShootingCluster) {
                ((ShootingCluster) animationTimer).resume();
            } else if (animationTimer instanceof ClusterFragmentAnimation) {
                ((ClusterFragmentAnimation) animationTimer).resume();
            } else {
                animationTimer.start();
            }
        }
        for (Transition transition : game.getTransitions()) {
            transition.play();
        }
        for (Timeline timeline : game.getTimelines()) {
            timeline.play();
        }
        for (MediaPlayer mediaPlayer : game.getMediaPlayers()) {
            mediaPlayer.pause();
        }
    }

    public void generateRandomTank(Game game) {
        Random random = new Random();
        ShooterTank shooterTank = new ShooterTank(random.nextBoolean(), 0.1, new MovableComponentsMove(game), random.nextDouble(200, 800), game);
        ((MovableComponentsMove) shooterTank.getRunAnimation()).setMovableComponents(shooterTank);
        game.getComponents().add(shooterTank);
    }

    public void generateNextWave(Game game) {
      game.generateNextWave();
    }

    public void increaseHp(Game game) {
        game.increaseHp();
    }

    public void freeze(Game game) {
        if (game.getIceAbility() == 100) {
            Timeline freezTimeline = new Timeline(new KeyFrame(Duration.seconds(7)));
            game.resetIceAbility();
            for (AnimationTimer animationTimer : game.getAnimationTimers()) {
                if (!(animationTimer instanceof ShootingBomb) &&
                        !(animationTimer instanceof BombletAnimation) &&
                        !(animationTimer instanceof ShootingRadioActiveBomb) &&
                        !(animationTimer instanceof ShootingCluster) &&
                        !((animationTimer instanceof ClusterFragmentAnimation))
                ) {
                    animationTimer.stop();
                }
            }
            for (Timeline timeline : game.getTimelines()) {
                timeline.pause();
            }
            for (FireAnimation fireAnimation : game.getFireAnimations()) {
                fireAnimation.getTimeline().play();
            }
            for (BlastAnimation blastAnimation : game.getBlastAnimations()) {
                blastAnimation.getTimeline().play();
            }
            for (RadioActiveAnimation radioActiveAnimation : game.getRadioActiveAnimations()) {
                radioActiveAnimation.getTimeline().play();
            }



            game.getPane().getChildren().forEach(node -> {
                node.getStyleClass().add("frost-effect");

                FadeTransition fadeIn = new FadeTransition(Duration.millis(500), node);
                fadeIn.setFromValue(0.5);
                fadeIn.setToValue(1.0);
                fadeIn.play();

                PauseTransition pause = new PauseTransition(Duration.seconds(6.6));
                pause.setOnFinished(event -> {
                    node.getStyleClass().remove("frost-effect");

                    FadeTransition fadeOut = new FadeTransition(Duration.millis(500), node);
                    fadeOut.setFromValue(1.0);
                    fadeOut.setToValue(0.5);

                    fadeOut.setOnFinished(e -> {
                        FadeTransition fadeBack = new FadeTransition(Duration.millis(500), node);
                        fadeBack.setFromValue(0.5);
                        fadeBack.setToValue(1.0);
                        fadeBack.play();
                    });
                    fadeOut.play();

                });
                pause.play();
            });
            freezTimeline.play();
            freezTimeline.setCycleCount(1);
            game.addTimeline(freezTimeline);

            freezTimeline.setOnFinished(actionEvent -> {
                for (AnimationTimer animationTimer : game.getAnimationTimers()) {
                    if (!(animationTimer instanceof ShootingBomb) &&
                            !(animationTimer instanceof BombletAnimation) &&
                            !(animationTimer instanceof ShootingRadioActiveBomb) &&
                            !(animationTimer instanceof ShootingCluster) &&
                            !((animationTimer instanceof ClusterFragmentAnimation))
                    ) {
                        animationTimer.start();
                    }
                }
                for (Timeline timeline : game.getTimelines()) {
                    timeline.play();
                }
            });
        }
    }
}
